/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.datagen;

import com.drmangotea.tfmg.TFMG;
import com.drmangotea.tfmg.TFMGRegistries;
import com.drmangotea.tfmg.base.annotation.NothingNullByDefault;
import com.drmangotea.tfmg.registry.TFMGEngineFuelTypes;
import com.drmangotea.tfmg.registry.TFMGFireExtinguisherFuelTypes;
import com.drmangotea.tfmg.registry.TFMGFlamethrowerFuelTypes;
import com.drmangotea.tfmg.worldgen.TFMGBiomeModifiers;
import com.drmangotea.tfmg.worldgen.TFMGConfiguredFeatures;
import com.drmangotea.tfmg.worldgen.TFMGPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@NothingNullByDefault
public class TFMGGeneratedEntriesProvider extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(TFMGRegistries.FLAMETHROWER_FUEL_TYPE, TFMGFlamethrowerFuelTypes::bootstrap)
            .add(TFMGRegistries.ENGINE_FUEL_TYPE, TFMGEngineFuelTypes::bootstrap)
            .add(TFMGRegistries.FIRE_EXTINGUISHER_FUEL_TYPE, TFMGFireExtinguisherFuelTypes::bootstrap)
            .add(Registries.CONFIGURED_FEATURE, TFMGConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, TFMGPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, TFMGBiomeModifiers::bootstrap)
            .add(Registries.DAMAGE_TYPE, TFMGDamageTypes::bootstrap);


    public TFMGGeneratedEntriesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(TFMG.MOD_ID));
    }

    @Override
    public String getName() {
        return "TFMG's Generated Registry Entries";
    }
}
