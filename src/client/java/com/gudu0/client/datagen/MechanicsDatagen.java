package com.gudu0.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class MechanicsDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(MechanicsAdvancementProvider::new);
        pack.addProvider(MechanicsRecipeProvider::new);
        pack.addProvider(MechanicsItemTagProvider::new);
        pack.addProvider(MechanicsLootTableProvider::new);
        pack.addProvider(MechanicsEnglishLanguageProvider::new);
    }

}