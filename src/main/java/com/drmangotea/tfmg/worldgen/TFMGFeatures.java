/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.worldgen;


import com.drmangotea.tfmg.TFMG;
import com.drmangotea.tfmg.worldgen.deposits.DepositFeatureConfig;
import com.drmangotea.tfmg.worldgen.deposits.OilDepositFeature;
import com.drmangotea.tfmg.worldgen.deposits.OilWellFeature;
import com.drmangotea.tfmg.worldgen.deposits.WellFeatureConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class TFMGFeatures {


    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, TFMG.MOD_ID);

    public static final DeferredHolder<Feature<?>, OilDepositFeature> OIL_DEPOSIT =
            FEATURES.register("oil_deposit", () -> new OilDepositFeature(DepositFeatureConfig.CODEC));

    public static final DeferredHolder<Feature<?>, OilWellFeature> OIL_WELL =
            FEATURES.register("oil_well", () -> new OilWellFeature(WellFeatureConfig.CODEC));

    public static void register(IEventBus modEventBus) {
        FEATURES.register(modEventBus);
    }
}
