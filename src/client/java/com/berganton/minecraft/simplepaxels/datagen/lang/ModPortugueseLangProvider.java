package com.berganton.minecraft.simplepaxels.datagen.lang;

import java.util.concurrent.CompletableFuture;

import com.berganton.minecraft.simplepaxels.block.ModBlocks;
import com.berganton.minecraft.simplepaxels.item.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

public class ModPortugueseLangProvider extends FabricLanguageProvider {
    protected ModPortugueseLangProvider(FabricDataOutput dataOutput, CompletableFuture<WrapperLookup> registryLookup) {
        super(dataOutput, "pt_br", registryLookup);
    }

    @Override
    public void generateTranslations(WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModBlocks.ASSEMBLING_TABLE, "Bancada de Montagem");
        translationBuilder.add(ModItems.WOODEN_PAXEL, "Paxel de Madeira");
        translationBuilder.add(ModItems.STONE_PAXEL, "Paxel de Pedra");
        translationBuilder.add(ModItems.IRON_PAXEL, "Paxel de Ferro");
        translationBuilder.add(ModItems.GOLDEN_PAXEL, "Paxel de Ouro");
        translationBuilder.add(ModItems.DIAMOND_PAXEL, "Paxel de Diamante");
        translationBuilder.add(ModItems.NETHERITE_PAXEL, "Paxel de Netherita");
    }
}
