/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.datagen.recipes.values.create;

import com.drmangotea.tfmg.TFMG;
import com.drmangotea.tfmg.content.items.weapons.fire_extinguisher.FireExtinguisherItem;
import com.drmangotea.tfmg.registry.TFMGBlocks;
import com.drmangotea.tfmg.registry.TFMGFluids;
import com.drmangotea.tfmg.registry.TFMGItems;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.concurrent.CompletableFuture;

import static com.drmangotea.tfmg.datagen.recipes.TFMGRecipeProvider.F.*;
import static com.drmangotea.tfmg.registry.TFMGDataComponents.AMOUNT;

@SuppressWarnings("unused")
public class TFMGFillingRecipeGen extends FillingRecipeGen {

    GeneratedRecipe

            HARDENED_PLANKS = create(TFMG.asResource("hardened_planks"), b -> b
            .require(ItemTags.PLANKS)
            .require(TFMGFluids.CREOSOTE.getSource(), 250)
            .output(TFMGBlocks.HARDENED_PLANKS)),

    NAPALM_POTATO = create(TFMG.asResource("napalm_potato"), b -> b
            .require(Items.POTATO)
            .require(TFMGFluids.NAPALM.getSource(), 500)
            .output(TFMGItems.NAPALM_POTATO)),


    //GAS TANKS

    LPG_TANK = create(TFMG.asResource("lpg_tank"), b -> b
            .require(Items.BUCKET)
            .require(SizedFluidIngredient.of(lpg(), 1000))
            .output(lpgTank())
    ),
    //BUTANE_TANK = create("butane_tank"), b -> b
    //        .require(butane(), 1000)
    //        .output(butaneTank())
    //),
    //PROPANE_TANK = create("propane_tank"), b -> b
    //        .require(propane(), 1000)
    //        .output(propaneTank())
    //),
    HYDROGEN_TANK = create(TFMG.asResource("hydrogen_tank"), b -> b
            .require(Items.BUCKET)
            .require(SizedFluidIngredient.of(hydrogen(), 1000))
            .output(hydrogenTank())
    ),
            FURNACE_GAS_TANK = create(TFMG.asResource("furnace_gas_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(blastFurnaceGas(), 1000))
                    .output(furnaceGasTank())
            ),
            ETHYLENE_TANK = create(TFMG.asResource("ethylene_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(ethylene(), 1000))
                    .output(ethyleneTank())
            ),
            PROPYLENE_TANK = create(TFMG.asResource("propylene_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(propylene(), 1000))
                    .output(propyleneTank())
            ),
            NEON_TANK = create(TFMG.asResource("neon_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(neon(), 1000))
                    .output(neonTank())
            ),
            CARBON_DIOXIDE_TANK = create(TFMG.asResource("carbon_dioxide_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(carbonDioxide(), 1000))
                    .output(carbonDioxideTank())
            ),
            AIR_TANK = create(TFMG.asResource("air_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(air(), 1000))
                    .output(airTank())
            ),
            HOT_AIR_TANK = create(TFMG.asResource("hot_air_tank"), b -> b
                    .require(Items.BUCKET)
                    .require(SizedFluidIngredient.of(hotAir(), 1000))
                    .output(hotAirTank())
            ),
            FILLED_FIRE_EXTINGUISHER = create("filled_fire_extinguisher", b -> b
                    .require(TFMGItems.FIRE_EXTINGUISHER)
                    .require(SizedFluidIngredient.of(carbonDioxide(), 1000))
                    .output(createFilledExtinguisherStack())
            );

    // Helper method to create the filled extinguisher ItemStack
    private static ItemStack createFilledExtinguisherStack() {
        ItemStack stack = new ItemStack(TFMGItems.FIRE_EXTINGUISHER.get());
        stack.set(AMOUNT, FireExtinguisherItem.DRY_ICE_CAPACITY);
        return stack;
    }

    public TFMGFillingRecipeGen(PackOutput generator, CompletableFuture<HolderLookup.Provider> registries) {
        super(generator, registries, TFMG.MOD_ID);
    }
}