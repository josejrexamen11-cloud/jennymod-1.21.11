package com.jennymod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JennyMod implements ModInitializer {
    public static final String MOD_ID = "jennymod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final EntityType<JennyEntity> JENNY = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(MOD_ID, "jenny"),
            EntityType.Builder.create(JennyEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.6F, 1.8F)
                    .build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(MOD_ID, "jenny")))
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(JENNY, JennyEntity.createAttributes());
        LOGGER.info("Jenny Companion initialized for Minecraft 1.21.11.");
    }
}
