package com.berganton.minecraft.simplepaxels.item;

import com.berganton.minecraft.simplepaxels.tag.ModBlockTags;

import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.ActionResult;

public class PaxelItem extends MiningToolItem {
    private final AxeItem axeItem;
    private final PickaxeItem pickaxeItem;
    private final ShovelItem shovelItem;

    private PaxelItem(ToolMaterial material, Item.Settings settings, AxeItem axeItem, PickaxeItem pickaxeItem, ShovelItem shovelItem) {
        super(material, ModBlockTags.PAXEL_MINEABLE, settings);
        this.axeItem = axeItem;
        this.pickaxeItem = pickaxeItem;
        this.shovelItem = shovelItem;
    }

    private static PaxelItem factory(AxeItem axeItem, PickaxeItem pickaxeItem, ShovelItem shovelItem, Item.Settings settings) {
        ToolMaterial axeMaterial = axeItem.getMaterial();
        ToolMaterial pickaxeMaterial = pickaxeItem.getMaterial();
        ToolMaterial shovelMaterial = shovelItem.getMaterial();

        if (!axeMaterial.equals(pickaxeMaterial) || !pickaxeMaterial.equals(shovelMaterial)) {
            throw new RuntimeException("The AxeItem, PickaxeItem and ShovelItem must be of the same ToolMaterial");
        }

        settings.attributeModifiers(axeItem.getComponents().get(DataComponentTypes.ATTRIBUTE_MODIFIERS));
        ToolMaterial material = new TripleDurabilityToolMaterialWrapper(axeMaterial);

        return new PaxelItem(material, settings, axeItem, pickaxeItem, shovelItem);
    }

    public static PaxelItem factory(Item axeItem, Item pickaxeItem, Item shovelItem) {
        return factory((AxeItem) axeItem, (PickaxeItem) pickaxeItem, (ShovelItem) shovelItem, new Item.Settings());
    }

    public static PaxelItem factory(Item axeItem, Item pickaxeItem, Item shovelItem, Item.Settings settings) {
        return factory((AxeItem) axeItem, (PickaxeItem) pickaxeItem, (ShovelItem) shovelItem, settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        ActionResult axeResult = axeItem.useOnBlock(context);
        return axeResult.isAccepted() ? axeResult : shovelItem.useOnBlock(context);
    }

    public AxeItem getAxeItem() {
        return axeItem;
    }

    public PickaxeItem getPickaxeItem() {
        return pickaxeItem;
    }

    public ShovelItem getShovelItem() {
        return shovelItem;
    }

    private static record TripleDurabilityToolMaterialWrapper(ToolMaterial baseToolMaterial) implements ToolMaterial {
        @Override
        public int getDurability() {
            return baseToolMaterial().getDurability() * 3;
        }

        @Override
        public float getMiningSpeedMultiplier() {
            return baseToolMaterial().getMiningSpeedMultiplier();
        }

        @Override
        public float getAttackDamage() {
            return baseToolMaterial().getAttackDamage();
        }

        @Override
        public TagKey<Block> getInverseTag() {
            return baseToolMaterial().getInverseTag();
        }

        @Override
        public int getEnchantability() {
            return baseToolMaterial().getEnchantability();
        }

        @Override
        public Ingredient getRepairIngredient() {
            return baseToolMaterial().getRepairIngredient();
        }
    }
}
