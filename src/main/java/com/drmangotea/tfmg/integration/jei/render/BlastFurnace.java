/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.integration.jei.render;

import com.drmangotea.tfmg.registry.TFMGBlocks;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.WallSide;

import static net.minecraft.world.level.block.WallBlock.*;

public class BlastFurnace extends AnimatedKinetics {
    public BlastFurnace() {}

    public boolean topHatch = false;
    public boolean tuyere = false;

    @Override
    public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
        PoseStack matrixStack = graphics.pose();
        matrixStack.pushPose();
        matrixStack.translate(xOffset, yOffset, 200);
        matrixStack.mulPose(Axis.XP.rotationDegrees(-15.5f));
        matrixStack.mulPose(Axis.YP.rotationDegrees(22.5f));
        int scale = 23;

        blockElement(TFMGBlocks.BLAST_FURNACE_OUTPUT.getDefaultState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH))
                .atLocal(0,0,0)
                .scale(scale)
                .render(graphics);
        blockElement(TFMGBlocks.FIREPROOF_BRICKS.getDefaultState())
                .atLocal(0,0,-1)
                .scale(scale)
                .render(graphics);

        for(int i = 0; i < 4; i++) {
            if(i != 0)
                blockElement(TFMGBlocks.FIREPROOF_BRICKS.getDefaultState())
                        .atLocal(0, -i, 0)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICKS.getDefaultState())
                        .atLocal(0, -i, -2)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICKS.getDefaultState())
                        .atLocal(-1, -i, -1)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICKS.getDefaultState())
                        .atLocal(1, -i, -1)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICK_REINFORCEMENT.getDefaultState().setValue(NORTH_WALL, WallSide.TALL).setValue(WEST_WALL, WallSide.TALL))
                        .atLocal(1, -i, 0)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICK_REINFORCEMENT.getDefaultState().setValue(SOUTH_WALL, WallSide.TALL).setValue(WEST_WALL, WallSide.TALL))
                        .atLocal(1, -i, -2)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICK_REINFORCEMENT.getDefaultState().setValue(NORTH_WALL, WallSide.TALL).setValue(EAST_WALL, WallSide.TALL))
                        .atLocal(-1, -i, 0)
                        .scale(scale)
                        .render(graphics);
                blockElement(TFMGBlocks.FIREPROOF_BRICK_REINFORCEMENT.getDefaultState().setValue(SOUTH_WALL, WallSide.TALL).setValue(EAST_WALL, WallSide.TALL))
                        .atLocal(-1, -i, -2)
                        .scale(scale)
                        .render(graphics);
        }

        if (topHatch) {
            blockElement(TFMGBlocks.BLAST_FURNACE_HATCH.getDefaultState())
                    .atLocal(0, -4, -1)
                    .scale(scale)
                    .render(graphics);
        }
        if (tuyere) {
            blockElement(TFMGBlocks.BLAST_FURNACE_HATCH.getDefaultState())
                    .atLocal(-1, -1, -1)
                    .scale(scale)
                    .render(graphics);
        }

        matrixStack.scale(scale, -scale, scale);
        matrixStack.translate(0, -1.8, 0);
        matrixStack.popPose();
    }
}
