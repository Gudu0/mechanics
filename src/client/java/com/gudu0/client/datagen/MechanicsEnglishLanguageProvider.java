package com.gudu0.client.datagen;

import com.gudu0.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class MechanicsEnglishLanguageProvider extends FabricLanguageProvider {
    protected MechanicsEnglishLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        //Item Names
        translationBuilder.add(ModItems.SUSPICIOUS_SUBSTANCE, "Suspicious Substance");
        translationBuilder.add(ModItems.LIGHTNING_STICK, "Lightning Stick");
        translationBuilder.add(ModItems.LAWN_MOWER, "Lawn Mower");

        //Item Tooltips
        translationBuilder.add("mechanics.item.tooltip.lightning_stick", "This is an extremely powerful weapon that can summon lighting bolts.");
        translationBuilder.add("mechanics.item.tooltip.suspicious_substance", "Weird Substance");
        translationBuilder.add("mechanics.item.tooltip.lawn_mower", "Mow your grass with this machine!");

        //CreativeModeTab (ItemGroup)
        translationBuilder.add(ModItems.MECHANICS_GROUP_KEY.getValue(), "Mechanics");

        //
    }
}
