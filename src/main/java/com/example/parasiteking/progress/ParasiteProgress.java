package com.example.parasiteking.progress;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParasiteProgress {
    public static final Map<UUID, Integer> BIOMASS = new ConcurrentHashMap<>();
    public static final Map<UUID, Integer> STAGE = new ConcurrentHashMap<>();
    public static final Map<UUID, Set<String>> UNLOCKED = new ConcurrentHashMap<>();
    public static final Map<UUID, Boolean> CHOICE_LOCKED = new ConcurrentHashMap<>();
    public static final Map<UUID, Boolean> DISGUISED = new ConcurrentHashMap<>();
    public static final Map<UUID, Boolean> IN_MONSTER_FORM = new ConcurrentHashMap<>();

    public static int getBiomass(ServerPlayerEntity p) {
        return BIOMASS.computeIfAbsent(p.getUuid(), k -> 0);
    }
    public static void addBiomass(ServerPlayerEntity p, int amount) {
        BIOMASS.merge(p.getUuid(), amount, Integer::sum);
        recalcStage(p);
    }
    public static int getStage(ServerPlayerEntity p) {
        return STAGE.computeIfAbsent(p.getUuid(), k -> 1);
    }
    public static Set<String> getUnlocked(ServerPlayerEntity p) {
        return UNLOCKED.computeIfAbsent(p.getUuid(), k -> new HashSet<>());
    }
    public static boolean isInfected(ServerPlayerEntity p) {
        return CHOICE_LOCKED.getOrDefault(p.getUuid(), false);
    }
    public static boolean isDisguised(ServerPlayerEntity p) {
        return DISGUISED.getOrDefault(p.getUuid(), false);
    }
    public static boolean inMonsterForm(ServerPlayerEntity p) {
        return IN_MONSTER_FORM.getOrDefault(p.getUuid(), false);
    }

    public static void setInfected(ServerPlayerEntity p) {
        CHOICE_LOCKED.put(p.getUuid(), true);
        STAGE.put(p.getUuid(), 1);
        BIOMASS.merge(p.getUuid(), 15, Integer::sum);
    }

    public static void onJoin(ServerPlayerEntity p) {
        BIOMASS.putIfAbsent(p.getUuid(), 0);
        STAGE.putIfAbsent(p.getUuid(), 1);
    }

    public static void recalcStage(ServerPlayerEntity p) {
        int purchased = getUnlocked(p).size();
        int stage;
        if (purchased >= 28) stage = 5;
        else if (purchased >= 21) stage = 4;
        else if (purchased >= 14) stage = 3;
        else if (purchased >= 7) stage = 2;
        else stage = 1;
        int prev = STAGE.getOrDefault(p.getUuid(), 1);
        STAGE.put(p.getUuid(), stage);
        if (stage > prev) {
            p.sendMessage(Text.literal("§d§lВы достигли " + stage + "-й стадии эволюции!"), false);
        }
    }

    public static void tickServer(ServerWorld world) {
        for (ServerPlayerEntity p : world.getPlayers()) {
            if (p.age % 100 == 0 && isInfected(p)) {
                getUnlocked(p).add("tick_" + p.age);
            }
        }
    }
}
