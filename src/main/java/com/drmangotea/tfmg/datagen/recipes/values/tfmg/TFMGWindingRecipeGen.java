/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.datagen.recipes.values.tfmg;

import com.drmangotea.tfmg.TFMG;
import com.drmangotea.tfmg.datagen.recipes.builder.WindingRecipeGen;
import com.drmangotea.tfmg.registry.TFMGBlocks;
import com.drmangotea.tfmg.registry.TFMGItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

import static com.drmangotea.tfmg.datagen.recipes.TFMGRecipeProvider.I.*;


@SuppressWarnings("unused")
public class TFMGWindingRecipeGen extends WindingRecipeGen {

    GeneratedRecipe


            ELECTROMAGNETIC_COIL = create("electromagnetic_coil", b -> b
            .require(TFMGItems.UNFINISHED_ELECTROMAGNETIC_COIL)
            .require(TFMGItems.COPPER_SPOOL)
            .output(coil100Turns())
            .duration(100)),
            LARGE_COIL = create("large_coil", b -> b
                    .require(TFMGBlocks.LAMINATED_MAGNETIC_ALLOY_BLOCK)
                    .require(TFMGItems.COPPER_SPOOL)
                    .output(largeCoil100Turns())
                    .duration(100));


    public TFMGWindingRecipeGen(PackOutput generator, CompletableFuture<HolderLookup.Provider> registries) {
        super(generator, registries, TFMG.MOD_ID);
    }


}