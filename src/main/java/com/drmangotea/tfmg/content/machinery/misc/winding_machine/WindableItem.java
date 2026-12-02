package com.drmangotea.tfmg.content.machinery.misc.winding_machine;

import net.minecraft.core.component.DataComponentType;

public interface WindableItem {
	
	SpoolItem getSpool();
	
	DataComponentType<Integer> getComponent();
	
}
