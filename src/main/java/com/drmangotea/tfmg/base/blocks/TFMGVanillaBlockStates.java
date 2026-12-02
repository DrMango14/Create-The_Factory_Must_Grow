/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.base.blocks;

import com.drmangotea.tfmg.TFMG;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.neoforged.neoforge.client.model.generators.ModelFile;

public class TFMGVanillaBlockStates {
    //WALL
    public static void generateWallBlockState(DataGenContext<Block, WallBlock> ctx, RegistrateBlockstateProvider prov, String name) {
        prov.wallBlock(ctx.get(), name, TFMG.asResource("block/" + name));
    }
    public static void generateWallBlockState(DataGenContext<Block, WallBlock> ctx, RegistrateBlockstateProvider prov, String name, String texture) {
        prov.wallBlock(ctx.get(), name, TFMG.asResource("block/" + texture));
    }

    public static ItemBuilder<BlockItem, BlockBuilder<WallBlock, CreateRegistrate>> transformWallItem(
            ItemBuilder<BlockItem, BlockBuilder<WallBlock, CreateRegistrate>> builder, String name
	) {
        builder.model((c, p) -> p.wallInventory(c.getName(), TFMG.asResource("block/" + name)));
        return builder;
    }

    //STAIR
    public static void generateStairBlockState(DataGenContext<Block, StairBlock> ctx, RegistrateBlockstateProvider prov, String name) {
        prov.stairsBlock(ctx.get(), name, TFMG.asResource("block/" + name));
    }
    public static void generateStairBlockState(DataGenContext<Block, StairBlock> ctx, RegistrateBlockstateProvider prov, String name, String texture) {
        prov.stairsBlock(ctx.get(), name, TFMG.asResource("block/" + texture));
    }

    public static ItemBuilder<BlockItem, BlockBuilder<StairBlock, CreateRegistrate>> transformStairItem(
            ItemBuilder<BlockItem, BlockBuilder<StairBlock, CreateRegistrate>> builder, String variantName
	) {
        return builder;
    }

    //SLAB
    public static void generateSlabBlockState(DataGenContext<Block, SlabBlock> ctx, RegistrateBlockstateProvider prov, String name) {
		generateSlabBlockState(ctx, prov, name, name);
    }
    public static void generateSlabBlockState(DataGenContext<Block, SlabBlock> ctx, RegistrateBlockstateProvider prov, String name, String texture) {
        ResourceLocation textureRl = TFMG.asResource("block/" + texture);

        ModelFile bottom = prov.models()
                .slab(name + "_bottom", textureRl, textureRl, textureRl);
        ModelFile top = prov.models()
                .slabTop(name + "_top", textureRl, textureRl, textureRl);
        ModelFile doubleSlab = prov.models()
                .getExistingFile(prov.modLoc("block/" + name));

        prov.slabBlock(ctx.get(), bottom, top, doubleSlab);
    }

    public static ItemBuilder<BlockItem, BlockBuilder<SlabBlock, CreateRegistrate>> transformSlabItem(
            ItemBuilder<BlockItem, BlockBuilder<SlabBlock, CreateRegistrate>> builder, String variantName
	) {
        return builder;
    }
}
