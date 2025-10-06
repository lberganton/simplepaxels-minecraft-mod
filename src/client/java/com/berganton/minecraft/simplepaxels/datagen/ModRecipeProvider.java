package com.berganton.minecraft.simplepaxels.datagen;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import com.berganton.minecraft.simplepaxels.item.ModItems;
import com.berganton.minecraft.simplepaxels.item.PaxelItem;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        Set.of(
            (PaxelItem) ModItems.WOODEN_PAXEL,
            (PaxelItem) ModItems.STONE_PAXEL,
            (PaxelItem) ModItems.IRON_PAXEL,
            (PaxelItem) ModItems.GOLDEN_PAXEL,
            (PaxelItem) ModItems.DIAMOND_PAXEL,
            (PaxelItem) ModItems.NETHERITE_PAXEL
        ).forEach(paxel ->
            ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, paxel)
                .input('A', paxel.getAxeItem())
                .input('S', paxel.getShovelItem())
                .input('P', paxel.getPickaxeItem())
                .input('/', Items.STICK)
                .pattern("ASP")
                .pattern(" / ")
                .pattern(" / ")
                .criterion(FabricRecipeProvider.hasItem(paxel), FabricRecipeProvider.conditionsFromItem(paxel))
                .offerTo(exporter)
        );

        offerNetheriteUpgradeRecipe(exporter, ModItems.DIAMOND_PAXEL, RecipeCategory.TOOLS, ModItems.NETHERITE_PAXEL);
    }
}
