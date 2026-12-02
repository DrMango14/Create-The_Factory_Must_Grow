/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.electricity.content.devices.segmented_display;

import com.drmangotea.tfmg.base.annotation.NothingNullByDefault;
import com.drmangotea.tfmg.base.blocks.TFMGHorizontalDirectionalBlock;
import com.drmangotea.tfmg.content.electricity.IElectric;
import com.drmangotea.tfmg.registry.TFMGBlockEntities;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.equipment.clipboard.ClipboardEntry;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.function.BiConsumer;

@NothingNullByDefault
public class SegmentedDisplayBlock extends TFMGHorizontalDirectionalBlock implements IBE<SegmentedDisplayBlockEntity> {
    public SegmentedDisplayBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void onPlace(BlockState pState, Level level, BlockPos pos, BlockState pOldState, boolean pIsMoving) {
        withBlockEntityDo(level,pos, IElectric::onPlace);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        IBE.onRemove(state, level, pos, newState);
    }

    public static void walkParts(LevelAccessor world, BlockPos start, BiConsumer<BlockPos, Integer> callback) {
        BlockState state = world.getBlockState(start);
        if (!(state.getBlock() instanceof SegmentedDisplayBlock))
            return;

        BlockPos currentPos = start;
        Direction left = state.getValue(FACING).getClockWise();
        Direction right = left.getOpposite();

        while (true) {
            BlockPos nextPos = currentPos.relative(left);
            if (!areDisplaysEqual(world.getBlockState(nextPos), state))
                break;
            currentPos = nextPos;
        }

        int index = 0;

        while (true) {
            final int rowPosition = index;
            callback.accept(currentPos, rowPosition);
            BlockPos nextPos = currentPos.relative(right);
            if (!areDisplaysEqual(world.getBlockState(nextPos), state))
                break;
            currentPos = nextPos;
            index++;
        }
    }
	
	public void write(LevelAccessor world, BlockPos start, String text) {
		walkParts(world, start, (blockPos, rowPos) -> withBlockEntityDo(world, blockPos, be -> be.displayCustomText(text, rowPos)));
	}

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.isEmpty()) {
            withBlockEntityDo(world, pos, SegmentedDisplayBlockEntity::clearCustomText);
            return ItemInteractionResult.SUCCESS;
        }

        DyeColor dye = DyeColor.getColor(stack);

        if (dye != null) {
            walkParts(world, pos, (currentPos, rowPosition) -> {
                world.playSound(null, pos, SoundEvents.DYE_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
                withBlockEntityDo(world, currentPos, be -> be.setColor(dye));
            });
            return ItemInteractionResult.SUCCESS;
        }
		
		if (stack.is(AllBlocks.CLIPBOARD.asItem())) {
			String string = ClipboardEntry.getLastViewedEntries(stack).getFirst().text.getString().split("\n")[0];
			write(world, pos, string);
			return ItemInteractionResult.SUCCESS;
		}
		
        if (!(stack.is(Items.NAME_TAG) && stack.has(DataComponents.CUSTOM_NAME)))
			return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
		
        String tagUsed = stack.getOrDefault(DataComponents.CUSTOM_NAME, Component.empty()).getString();
        write(world, pos, tagUsed);
        return ItemInteractionResult.SUCCESS;
    }



    public static boolean areDisplaysEqual(BlockState blockState, BlockState otherState) {
        if (!(blockState.getBlock() instanceof SegmentedDisplayBlock))
            return false;
        return otherState.getBlock() instanceof SegmentedDisplayBlock;
    }

    @Override
    public Class<SegmentedDisplayBlockEntity> getBlockEntityClass() {
        return SegmentedDisplayBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends SegmentedDisplayBlockEntity> getBlockEntityType() {
        return TFMGBlockEntities.SEGMENTED_DISPLAY.get();
    }
}
