/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.electricity.content.power_transmission.transformers.large;


import com.drmangotea.tfmg.base.lang.TFMGLang;
import com.drmangotea.tfmg.content.machinery.misc.winding_machine.SpoolItem;
import com.drmangotea.tfmg.content.machinery.misc.winding_machine.WindableItem;
import com.drmangotea.tfmg.registry.TFMGDataComponents;
import com.drmangotea.tfmg.registry.TFMGItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

@ParametersAreNonnullByDefault
public class LargeElectromagneticCoilItem extends BlockItem implements WindableItem {
    public LargeElectromagneticCoilItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(
			TFMGLang.translateDirect("tooltip.coils")
				.append(stack.getOrDefault(TFMGDataComponents.COIL_TURNS,0).toString())
				.withStyle(ChatFormatting.GREEN)
		);
        super.appendHoverText(stack, context, tooltip, flag);
    }
	
	@Override
	public SpoolItem getSpool() {
		return TFMGItems.COPPER_SPOOL.get();
	}
	
	@Override
	public DataComponentType<Integer> getComponent() {
		return TFMGDataComponents.COIL_TURNS;
	}

}
