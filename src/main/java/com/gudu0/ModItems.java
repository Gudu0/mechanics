package com.gudu0;

import com.gudu0.items.LawnMower;
import com.gudu0.items.LightningStick;
import com.gudu0.items.SuspiciousSubstance;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final RegistryKey<ItemGroup> MECHANICS_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(Mechanics.MOD_ID, "item_group"));
    public static final ItemGroup MECHANICS_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.SUSPICIOUS_SUBSTANCE))
            .displayName(Text.translatable(MECHANICS_GROUP_KEY.getValue().toTranslationKey()))
            .build();

    public static final Item SUSPICIOUS_SUBSTANCE = register(
            new SuspiciousSubstance(new Item.Settings()),
            SuspiciousSubstance.ITEM_ID
    );
    public static final Item LIGHTNING_STICK = register(
            new LightningStick(new Item.Settings()),
            LightningStick.ITEM_ID
    );
    public static final Item LAWN_MOWER = register(
            new LawnMower(new Item.Settings()),
            LawnMower.ITEM_ID
    );

    public static Item register(Item item, String id) {
        Identifier itemID = Identifier.of(Mechanics.MOD_ID, id);
        return Registry.register(Registries.ITEM, itemID, item);
    }

    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, MECHANICS_GROUP_KEY, MECHANICS_GROUP);
        ItemGroupEvents.modifyEntriesEvent(MECHANICS_GROUP_KEY).register((itemGroup) -> {
            itemGroup.add(ModItems.SUSPICIOUS_SUBSTANCE);
            itemGroup.add(ModItems.LIGHTNING_STICK);
            itemGroup.add(ModItems.LAWN_MOWER);
        });
    }
}