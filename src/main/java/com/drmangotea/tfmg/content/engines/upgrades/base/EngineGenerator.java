/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.engines.upgrades.base;

import com.drmangotea.tfmg.content.electricity.ElectricalProperties;
import com.drmangotea.tfmg.content.engines.types.AbstractSmallEngineBlockEntity;

public interface EngineGenerator {

	ElectricalProperties getProperties(AbstractSmallEngineBlockEntity engine);
	
	//TODO: review if these are still needed
    int getVoltageGeneration(AbstractSmallEngineBlockEntity engine);
    float getPowerGeneration(AbstractSmallEngineBlockEntity engine);
}
