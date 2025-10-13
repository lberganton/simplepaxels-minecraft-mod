package com.berganton.minecraft.simplepaxels.datagen.lang;

import java.util.concurrent.CompletableFuture;

import com.berganton.minecraft.simplepaxels.block.ModBlocks;
import com.berganton.minecraft.simplepaxels.item.ModItemGroup;
import com.berganton.minecraft.simplepaxels.item.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

public class ModEnglishLangProvider extends FabricLanguageProvider {
    protected ModEnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItemGroup.KEY, "SimplePaxels");
        translationBuilder.add(ModBlocks.ASSEMBLING_TABLE, "Assembling Table");
        translationBuilder.add(ModItems.WOODEN_PAXEL, "Wooden Paxel");
        translationBuilder.add(ModItems.STONE_PAXEL, "Stone Paxel");
        translationBuilder.add(ModItems.IRON_PAXEL, "Iron Paxel");
        translationBuilder.add(ModItems.GOLDEN_PAXEL, "Golden Paxel");
        translationBuilder.add(ModItems.DIAMOND_PAXEL, "Diamond Paxel");
        translationBuilder.add(ModItems.NETHERITE_PAXEL, "Netherite Paxel");
    }
}
