package com.gudu0;
//src/main/java/com/gudu0/ModEntities.java
import com.gudu0.entities.LawnMowerEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<LawnMowerEntity> LAWN_MOWER = register(
            "lawn_mower",
            EntityType.Builder.create(LawnMowerEntity::new, SpawnGroup.MISC)
                    .dimensions(1.0f, 1.0f) // 1x1 footprint you wanted
    );

    private static <T extends Entity> EntityType<T> register(String path, EntityType.Builder<T> builder) {
        RegistryKey<EntityType<?>> key =
                RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of("mechanics", path));
        return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key.getValue().toString()));
    }

    // Call this from your mod's onInitialize() so the class actually loads
    public static void register() {
        FabricDefaultAttributeRegistry.register(LAWN_MOWER, LawnMowerEntity.createLawnMowerAttributes());
    }
}