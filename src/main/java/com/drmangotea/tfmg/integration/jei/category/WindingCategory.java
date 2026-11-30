/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.integration.jei.category;

import com.drmangotea.tfmg.content.machinery.misc.winding_machine.SpoolItem;
import com.drmangotea.tfmg.integration.jei.TFMGJeiConstants;
import com.drmangotea.tfmg.integration.jei.render.WindingMachine;
import com.drmangotea.tfmg.recipes.WindingRecipe;
import com.drmangotea.tfmg.registry.TFMGDataComponents;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.processing.sequenced.SequencedRecipe;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class WindingCategory extends CreateRecipeCategory<WindingRecipe> {
    private final WindingMachine windingMachine = new WindingMachine();

    public WindingCategory(Info<WindingRecipe> info) {
        super(info);
    }

    public void setRecipe(IRecipeLayoutBuilder builder, WindingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 15, 9).setBackground(getRenderedSlot(), -1, -1).addIngredients(recipe.getIngredients().get(0));

        ItemStack coil = recipe.getIngredients().get(1).getItems()[0];
        coil.set(TFMGDataComponents.SPOOL_AMOUNT,recipe.getProcessingDuration());

        builder.addSlot(RecipeIngredientRole.INPUT, 15, 30).setBackground(getRenderedSlot(), -1, -1).addItemStack(coil);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 140, 28).setBackground(getRenderedSlot(), -1, -1).addItemStack(TFMGJeiConstants.getSingleResult(recipe));
    }

    public void draw(WindingRecipe recipe, IRecipeSlotsView iRecipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        AllGuiTextures.JEI_ARROW.render(graphics, 85, 32);
        AllGuiTextures.JEI_DOWN_ARROW.render(graphics, 43, 4);

        int coilColor = 0;

        if (recipe.getIngredients().get(1).getItems()[0].getItem() instanceof SpoolItem) {
            coilColor = recipe.getIngredients().get(1).getItems()[0].getBarColor();
        }
        this.windingMachine.draw(graphics, 48, 27,coilColor,true);
        graphics.drawString(Minecraft.getInstance().font, recipe.getProcessingDuration() + " Turns", 86.0F, 9.0F, 4210752, false);
    }

    public static class AssemblyWinding extends SequencedAssemblySubCategory {
        private final WindingMachine windingMachine = new WindingMachine();
        public AssemblyWinding() {
            super(25);
        }

        public void setRecipe(IRecipeLayoutBuilder builder, SequencedRecipe<?> recipe, IFocusGroup focuses, int x) {
            ItemStack coil = recipe.getRecipe().getIngredients().get(1).getItems()[0];
            coil.set(TFMGDataComponents.SPOOL_AMOUNT,recipe.getRecipe().getProcessingDuration());
            builder.addSlot(RecipeIngredientRole.INPUT, x + 4, 15).setBackground(CreateRecipeCategory.getRenderedSlot(), -1, -1).addItemStack(coil);
        }

        public void draw(SequencedRecipe<?> recipe, GuiGraphics graphics, double mouseX, double mouseY, int index) {
            PoseStack ms = graphics.pose();

            int coilColor = 0;
            var itemList = recipe.getRecipe().getIngredients().get(1).getItems()[0];
            if (itemList.getItem() instanceof SpoolItem) {
                coilColor = itemList.getBarColor();
            }
            windingMachine.offset = index;
            ms.pushPose();
            ms.translate(0.0, 67, 0.0);
            ms.scale(0.7F, 0.7F, 0.7F);
            this.windingMachine.draw(graphics, this.getWidth() / 2, 0, coilColor,false);
            ms.popPose();
        }
    }
}
