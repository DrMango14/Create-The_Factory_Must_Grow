/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.electricity.display_link;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ResistanceDisplaySource extends SingleLineDisplaySource {
    @Override
    protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats) {
        BlockEntity sourceBE = context.getSourceBlockEntity();
        if (!(sourceBE instanceof SmartBlockEntity smart))
            return EMPTY_LINE;
        //if (!(smart instanceof IOldElectric electric))
        //    return EMPTY_LINE;
//
        //float resistance = electric.voltageGeneration() > 0 ? electric.getGeneratorResistance() : electric.resistance();
//
        //if (smart.getBehaviour(ObservedElectricBehaviour.TYPE) != null) {
        //    IOldElectric observed = smart.getBehaviour(ObservedElectricBehaviour.TYPE).getObservedElectric();
        //    if (observed != null) resistance = observed.voltageGeneration() > 0 ? observed.getGeneratorResistance() : observed.resistance();
        //}
//
        //return Component.literal(TFMGUtils.formatUnits(resistance, "Ω"));
        return Component.empty();
    }

    @Override
    protected String getTranslationKey() {
        return "electricity.resistance";
    }

    @Override
    protected boolean allowsLabeling(DisplayLinkContext context) {
        return true;
    }
}
