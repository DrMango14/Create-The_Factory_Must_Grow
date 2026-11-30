/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.machinery.vat.industrial_mixer;

import com.drmangotea.tfmg.base.TFMGUtils;
import com.drmangotea.tfmg.base.annotation.NothingNullByDefault;
import com.drmangotea.tfmg.content.machinery.vat.base.VatBlock;
import com.drmangotea.tfmg.content.machinery.vat.industrial_mixer.mode.MixerMode;
import com.drmangotea.tfmg.registry.TFMGBlockEntities;
import com.drmangotea.tfmg.registry.TFMGDataComponents;
import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.concurrent.atomic.AtomicBoolean;

@NothingNullByDefault
public class IndustrialMixerBlock extends KineticBlock implements IBE<IndustrialMixerBlockEntity> {
    public IndustrialMixerBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return Direction.Axis.Y;
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face == Direction.UP;
    }

    @Override
    public void onRemove(BlockState state, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        VatBlock.updateVatState(state, pLevel, pPos.relative(Direction.DOWN));
        super.onRemove(state, pLevel, pPos, pNewState, pIsMoving);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.isEmpty()) {
            AtomicBoolean success = new AtomicBoolean(false);
            withBlockEntityDo(level, pos, (mixer) -> {
                if (!mixer.inventory.isEmpty()) {
                    TFMGUtils.returnItemToInventory(mixer.inventory, 0, player, hand);
                    mixer.onInventoryChanged(0);
                    success.set(true);
                }
            });
            if (success.get()) {
                return ItemInteractionResult.SUCCESS;
            }
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        AtomicBoolean success = new AtomicBoolean(false);
        withBlockEntityDo(level, pos, (mixer) -> {
            var mode = stack.getOrDefault(TFMGDataComponents.MIXER_MODE, MixerMode.Stored.NONE).mode().value();
            if (mode.isValid()) {
                boolean doInsert = true;
                if (!mixer.inventory.isEmpty()) {
                    if (ItemStack.isSameItemSameComponents(stack, mixer.inventory.getStackInSlot(0))) {
                        doInsert = false;
                    } else {
                        TFMGUtils.returnItemToInventory(mixer.inventory, 0, player, hand);
                        mixer.onInventoryChanged(0);
                    }
                }
                if (doInsert) {
                    mixer.inventory.insertItem(0, stack.copyWithCount(1), false);
                    mixer.onInventoryChanged(0);
                    stack.shrink(1);
                    success.set(true);
                }
            }
        });
        if (success.get()) {
            return ItemInteractionResult.SUCCESS;
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public void onPlace(BlockState state, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pIsMoving) {
        VatBlock.updateVatState(state, pLevel, pPos.relative(Direction.DOWN));
        super.onPlace(state, pLevel, pPos, pOldState, pIsMoving);
    }

    @Override
    public Class<IndustrialMixerBlockEntity> getBlockEntityClass() {
        return IndustrialMixerBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends IndustrialMixerBlockEntity> getBlockEntityType() {
        return TFMGBlockEntities.INDUSTRIAL_MIXER.get();
    }
}
