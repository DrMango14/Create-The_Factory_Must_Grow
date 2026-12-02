/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.engines.types.regular_engine;


import com.drmangotea.tfmg.content.engines.base.EngineBlock;
import com.drmangotea.tfmg.content.engines.types.AbstractSmallEngineBlockEntity;
import com.drmangotea.tfmg.registry.TFMGBlockEntities;
import com.drmangotea.tfmg.registry.TFMGItems;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class RegularEngineBlock extends EngineBlock implements IBE<RegularEngineBlockEntity> {

    public static final BooleanProperty EXTENDED = BooleanProperty.create("extended");

    public RegularEngineBlock(Properties properties) {
        super(properties);
    }


    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(EXTENDED);
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (level.getBlockEntity(pos) instanceof RegularEngineBlockEntity be && !be.isController() && level.getBlockEntity(be.controller) instanceof AbstractSmallEngineBlockEntity controller) {
            if (controller.nextComponent().test(itemStack))
                if (controller.componentsInventory.insertItem(itemStack)) {
                    if (!itemStack.is(TFMGItems.SCREWDRIVER.get()))
                        itemStack.shrink(1);
                    controller.playInsertionSound();
                    controller.updateRotation();
                    controller.setChanged();
                    controller.sendData();
                    return ItemInteractionResult.SUCCESS;
                }

            if(controller instanceof RegularEngineBlockEntity be1&&!be1.pistonInventory.isEmpty()&&!be1.pistonInventory.isEmpty())
                return super.useItemOn(stack, state, level, pos, player, hand, hitResult);

            if (itemStack.is(TFMGItems.SCREWDRIVER.get())&&be.pistonInventory.isEmpty()) {
                for (int i = controller.componentsInventory.components.size() - 1; i >= 0; i--) {
                    if (!controller.componentsInventory.getItem(i).isEmpty()) {
                        controller.dropItem(controller.componentsInventory.getItem(i));
                        controller.componentsInventory.setStackInSlot(i, ItemStack.EMPTY);
                        controller.playRemovalSound();
                        controller.updateRotation();
                        controller.setChanged();
                        controller.sendData();
                        return ItemInteractionResult.SUCCESS;
                    }
                }

            }

        }

        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }
	
    @Override
    public Class<RegularEngineBlockEntity> getBlockEntityClass() {
        return RegularEngineBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends RegularEngineBlockEntity> getBlockEntityType() {
        return TFMGBlockEntities.REGULAR_ENGINE.get();
    }
}
