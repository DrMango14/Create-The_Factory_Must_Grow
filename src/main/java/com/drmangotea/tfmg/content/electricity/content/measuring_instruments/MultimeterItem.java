/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.electricity.content.measuring_instruments;

import net.minecraft.world.item.Item;

public class MultimeterItem extends Item {
	public final int color;
	
	public MultimeterItem(Properties itemProperties, int color) {
		super(itemProperties);
		this.color = color;
	}


}
