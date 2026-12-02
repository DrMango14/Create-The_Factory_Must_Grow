/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.registry;

import com.drmangotea.tfmg.content.machinery.vat.base.registry.types.VatType;
import com.drmangotea.tfmg.content.machinery.vat.base.registry.types.VatTypeEntry;

import static com.drmangotea.tfmg.TFMG.REGISTRATE;

public class TFMGVatTypes {
    public static final VatTypeEntry CAST_IRON = register("cast_iron");
    public static final VatTypeEntry STEEL = register("steel");
    public static final VatTypeEntry FIREPROOF = register("fireproof");

    private static VatTypeEntry register(String name) {
        return REGISTRATE.vatType(name, VatType::new).register();
    }

    public static void init() {}
}
