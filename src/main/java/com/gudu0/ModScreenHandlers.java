package com.gudu0;
//src/main/java/com/gudu0/ModScreenHandlers.java

import com.gudu0.screen.LawnMowerScreenHandler;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ModScreenHandlers {
    // ScreenHandlerType's constructor is private in vanilla, but fabric-api's
    // access widener opens it up project-wide — same idea as how ModEntities
    // uses EntityType.Builder, just without a builder step here.
    public static final ScreenHandlerType<LawnMowerScreenHandler> LAWN_MOWER =
            Registry.register(
                    Registries.SCREEN_HANDLER,
                    Identifier.of("mechanics", "lawn_mower"),
                    new ScreenHandlerType<>(LawnMowerScreenHandler::new, FeatureSet.empty())
            );

    public static void register() {
    }
}