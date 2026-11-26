package com.example.parasiteking;

import com.example.parasiteking.block.ModBlocks;
import com.example.parasiteking.entity.ModEntities;
import com.example.parasiteking.item.ModItems;
import com.example.parasiteking.network.ParasiteNetworking;
import com.example.parasiteking.progress.ParasiteProgress;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParasiteKingMod implements ModInitializer {
    public static final String MODID = "parasiteking";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModBlocks.register();
        ModItems.register();
        FabricDefaultAttributeRegistry.register(ModEntities.LARVA,
                com.example.parasiteking.entity.LarvaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SPITTER,
                com.example.parasiteking.entity.SpitterEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.JUGGERNAUT,
                com.example.parasiteking.entity.JuggernautEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.MUTANT_PARASITE,
                com.example.parasiteking.entity.MutantParasiteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SOLDIER,
                com.example.parasiteking.entity.SoldierEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.CLEANER,
                com.example.parasiteking.entity.CleanerEntity.createAttributes());

        ParasiteNetworking.registerCommon();
        ServerTickEvents.END_WORLD_TICK.register(ParasiteProgress::tickServer);
        ServerPlayConnectionEvents.JOIN.register((h, s, srv) -> ParasiteProgress.onJoin(h.getPlayer()));
        CommandRegistrationCallback.EVENT.register((d, ra, e) -> {
            d.register(net.minecraft.server.command.CommandManager.literal("parasite_world").executes(ctx -> {
                var p = ctx.getSource().getPlayer();
                if (p != null) {
                    com.example.parasiteking.world.StructureSpawner.spawnAll(p);
                }
                return 1;
            }));
            d.register(net.minecraft.server.command.CommandManager.literal("parasite_biomass")
                    .then(net.minecraft.server.command.CommandManager.argument("amount",
                            com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 10000))
                            .executes(ctx -> {
                                var p = ctx.getSource().getPlayer();
                                if (p != null) {
                                    int amt = com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx, "amount");
                                    ParasiteProgress.addBiomass(p, amt);
                                }
                                return 1;
                            })));
        });
        LOGGER.info("ParasiteKingMod initialized");
    }
}
