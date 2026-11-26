package com.example.parasiteking.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static EntityType<LarvaEntity> LARVA;
    public static EntityType<SpitterEntity> SPITTER;
    public static EntityType<JuggernautEntity> JUGGERNAUT;
    public static EntityType<MutantParasiteEntity> MUTANT_PARASITE;
    public static EntityType<SoldierEntity> SOLDIER;
    public static EntityType<CleanerEntity> CLEANER;

    public static void register() {
        LARVA = Registry.register(Registries.ENTITY_TYPE, new Identifier("parasiteking", "larva"),
                FabricEntityTypeBuilder.<LarvaEntity>createMob()
                        .spawnGroup(SpawnGroup.MONSTER).entityFactory(LarvaEntity::new)
                        .dimensions(EntityDimensions.fixed(0.6f, 0.6f)).build());
        SPITTER = Registry.register(Registries.ENTITY_TYPE, new Identifier("parasiteking", "spitter"),
                FabricEntityTypeBuilder.<SpitterEntity>createMob()
                        .spawnGroup(SpawnGroup.MONSTER).entityFactory(SpitterEntity::new)
                        .dimensions(EntityDimensions.fixed(0.7f, 1.2f)).build());
        JUGGERNAUT = Registry.register(Registries.ENTITY_TYPE, new Identifier("parasiteking", "juggernaut"),
                FabricEntityTypeBuilder.<JuggernautEntity>createMob()
                        .spawnGroup(SpawnGroup.MONSTER).entityFactory(JuggernautEntity::new)
                        .dimensions(EntityDimensions.fixed(1.4f, 2.4f)).build());
        MUTANT_PARASITE = Registry.register(Registries.ENTITY_TYPE, new Identifier("parasiteking", "mutant_parasite"),
                FabricEntityTypeBuilder.<MutantParasiteEntity>createMob()
                        .spawnGroup(SpawnGroup.MONSTER).entityFactory(MutantParasiteEntity::new)
                        .dimensions(EntityDimensions.fixed(0.7f, 1.9f)).build());
        SOLDIER = Registry.register(Registries.ENTITY_TYPE, new Identifier("parasiteking", "soldier"),
                FabricEntityTypeBuilder.<SoldierEntity>createMob()
                        .spawnGroup(SpawnGroup.MONSTER).entityFactory(SoldierEntity::new)
                        .dimensions(EntityDimensions.fixed(0.6f, 1.95f)).build());
        CLEANER = Registry.register(Registries.ENTITY_TYPE, new Identifier("parasiteking", "cleaner"),
                FabricEntityTypeBuilder.<CleanerEntity>createMob()
                        .spawnGroup(SpawnGroup.MONSTER).entityFactory(CleanerEntity::new)
                        .dimensions(EntityDimensions.fixed(0.6f, 1.95f)).build());
    }
}
