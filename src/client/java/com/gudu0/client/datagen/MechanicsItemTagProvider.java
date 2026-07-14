package com.gudu0.client.datagen;

import com.gudu0.Mechanics;
import com.gudu0.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class MechanicsItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public static final TagKey<Item> MECHANICS_ITEMS = TagKey.of(Registries.ITEM.getKey(), Identifier.of(Mechanics.MOD_ID, "mechanics_items"));

    public MechanicsItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {

        getOrCreateTagBuilder(MECHANICS_ITEMS)
                .setReplace(false)
                .add(ModItems.LAWN_MOWER)
                .add(ModItems.SUSPICIOUS_SUBSTANCE)
                .add(ModItems.LIGHTNING_STICK);
    }
}