package com.berganton.minecraft.simplepaxels.datagen.lang;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SimplePaxelsLangGenerator {
    public static void initialize(FabricDataGenerator.Pack pack) {
        pack.addProvider(ModEnglishLangProvider::new);
        pack.addProvider(ModPortugueseLangProvider::new);
    }
}
