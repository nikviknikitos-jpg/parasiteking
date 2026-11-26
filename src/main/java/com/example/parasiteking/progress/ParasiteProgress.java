package com.example.parasiteking.progress;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParasiteProgress {
    public static final Map<UUID, Integer> BIOMASS = new ConcurrentHashMap<>();
    public static final Map<UUID, Integer> STAGE = new ConcurrentHashMap<>();
    public static final Map<UUID, Set<String>> UNLOCKED = new ConcurrentHashMap<>();
    public static final Map<UUID, Boolean> CHOICE_LOCKED = new ConcurrentHashMap<>();
    public static final Map<UUID, Boolean> DISGUISED = new ConcurrentHashMap<>();
    public static final Map<UUID, Boolean> IN_MONSTER_FORM = new ConcurrentHashMap<>();

    public static int getBiomass(Entity p) {
        if (p == null) return 0;
        return BIOMASS.computeIfAbsent(p.getUuid(), k -> 0);
    }

    public static void addBiomass(Entity p, int amount) {
        if (p == null) return;
        BIOMASS.merge(p.getUuid(), amount, Integer::sum);
        if ((Object) p instanceof ServerPlayerEntity sp) {
            recalcStage(sp);
        }
    }

    public static int getStage(Entity p) {
        if (p == null) return 1;
        return STAGE.computeIfAbsent(p.getUuid(), k -> 1);
    }

    public static Set<String> getUnlocked(Entity p) {
        if (p == null) return new HashSet<>();
        return UNLOCKED.computeIfAbsent(p.getUuid(), k -> new HashSet<>());
    }

    public static boolean isInfected(Entity p) {
        if (p == null) return false;
        return CHOICE_LOCKED.getOrDefault(p.getUuid(), false);
    }

    public static boolean isDisguised(Entity p) {
        if (p == null) return false;
        return DISGUISED.getOrDefault(p.getUuid(), false);
    }

    public static boolean inMonsterForm(Entity p) {
        if (p == null) return false;
        return IN_MONSTER_FORM.getOrDefault(p.getUuid(), false);
    }

    public static void setInfected(Entity p) {
        if (p == null) return;
        CHOICE_LOCKED.put(p.getUuid(), true);
        STAGE.put(p.getUuid(), 1);
        BIOMASS.merge(p.getUuid(), 15, Integer::sum);
    }

    public static void onJoin(PlayerEntity p) {
        if (p == null) return;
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
        // Стадии повышаются при прокачке навыков в древе
    }
}
