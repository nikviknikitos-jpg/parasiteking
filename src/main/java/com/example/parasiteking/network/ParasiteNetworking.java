package com.example.parasiteking.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;

public class ParasiteNetworking {
    public static final Identifier SELECT_LARVA = new Identifier("parasiteking", "select_larva");
    public static final Identifier EVOLVE = new Identifier("parasiteking", "evolve");

    public static void registerCommon() {
        ServerPlayNetworking.registerGlobalReceiver(SELECT_LARVA, (server, player, handler, buf, sender) -> {
            server.execute(() -> com.example.parasiteking.progress.ParasiteProgress.setInfected(player));
        });
        ServerPlayNetworking.registerGlobalReceiver(EVOLVE, (server, player, handler, buf, sender) -> {
            String id = buf.readString();
            server.execute(() -> {
                var unlocked = com.example.parasiteking.progress.ParasiteProgress.getUnlocked(player);
                unlocked.add(id);
                com.example.parasiteking.progress.ParasiteProgress.recalcStage(player);
            });
        });
    }
}
