/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.registry;


import com.drmangotea.tfmg.TFMG;
import com.mojang.blaze3d.systems.RenderSystem;
import net.createmod.catnip.gui.UIRenderHelper;
import net.createmod.catnip.gui.element.ScreenElement;
import net.createmod.catnip.theme.Color;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;


public enum TFMGGuiTextures implements ScreenElement {


    // SCREENS
    ELECTRICIANS_WRENCH("electricians_wrench", 0, 0, 188, 101),
    ENGINE_CONTROLLER("engine_controller", 0, 0, 179, 109),
    ACCUMULATOR_RACK("accumulator_rack", 0, 32, 220, 97),
    // JEI
    DISTILLATION_TOWER_TOP("distillation_tower", 0, 0, 44, 12),
    DISTILLATION_TOWER_MIDDLE("distillation_tower", 0, 12, 44, 24),
    DISTILLATION_TOWER_BOTTOM("distillation_tower", 0, 36, 44, 24),
    DISTILLATION_TOWER_FIRE("distillation_tower", 0, 60, 44, 12),
    BLAST_STOVE("distillation_tower", 60, 0, 45, 105),
    VAT("chemical_vat", 0, 0, 110, 84),
    VAT_MACHINE("chemical_vat", 112, 0, 24, 24),
    SLOT("chemical_vat", 112, 24, 20, 20),
    MIXER("chemical_vat", 136, 0, 38, 29),
    CENTRIFUGE("chemical_vat", 143, 30, 24, 29),
    ELECTRODE("chemical_vat", 189, 0, 8, 29),
    GRAPHITE_ELECTRODE("chemical_vat", 176, 0, 8, 29),
    FIREPROOF_BRICK_OVERLAY("chemical_vat", 0, 84, 96, 72),
    CAST_IRON_VAT_OVERLAY("chemical_vat", 0, 156, 110, 84),
    STEEL_VAT_OVERLAY("chemical_vat", 0, 0, 110, 84),
    VAT_FREEZER("chemical_vat",112,80,9,9),
    VAT_HEATER("chemical_vat", 112, 89, 9, 9),
    VAT_SUPERHEATER("chemical_vat", 112, 98, 9, 9),
    VAT_BAROMETER("chemical_vat",211,3,42,42),
    SHORTISH_ARROW("jei/widgets", 19, 20, 35, 9),
    DOWN_RIGHT_ARROW("jei/widgets", 0, 0, 16, 16)
    ;

    public final ResourceLocation location;
    public final int width;
    public final int height;
    public final int startX;
    public final int startY;

    TFMGGuiTextures(String location, int width, int height) {
        this(location, 0, 0, width, height);
    }

    TFMGGuiTextures(int startX, int startY) {
        this("icons", startX * 16, startY * 16, 16, 16);
    }

    TFMGGuiTextures(String location, int startX, int startY, int width, int height) {
        this(TFMG.MOD_ID, location, startX, startY, width, height);
    }

    TFMGGuiTextures(String namespace, String location, int startX, int startY, int width, int height) {
        this.location = ResourceLocation.fromNamespaceAndPath(namespace, "textures/gui/" + location + ".png");
        this.width = width;
        this.height = height;
        this.startX = startX;
        this.startY = startY;
    }


    public int getWidth() {
        return width;
    }


    public int getHeight() {
        return height;
    }

    @OnlyIn(Dist.CLIENT)
    public void bind() {
        RenderSystem.setShaderTexture(0, location);
    }

    @OnlyIn(Dist.CLIENT)
    public void render(GuiGraphics graphics, int x, int y) {
        graphics.blit(location, x, y, startX, startY, width, height);
    }

    @OnlyIn(Dist.CLIENT)
    public void render(GuiGraphics graphics, int x, int y, int u, int v, int width, int height) {
        graphics.blit(this.location, x, y, u, v, width, height, this.width, this.height);
    }

    @OnlyIn(Dist.CLIENT)
    public void render(GuiGraphics graphics, int x, int y, Color c) {
        bind();
        UIRenderHelper.drawColoredTexture(graphics, c, x, y, startX, startY, width, height);
    }

}
