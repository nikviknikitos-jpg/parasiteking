package com.example.parasiteking.world;

import com.example.parasiteking.block.ModBlocks;
import com.example.parasiteking.entity.ModEntities;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class StructureSpawner {
    public static void spawnAll(PlayerEntity p) {
        if (!(p instanceof ServerPlayerEntity sp) || !(p.getWorld() instanceof ServerWorld sw)) return;
        BlockPos base = sp.getBlockPos();
        buildOutpost(sw, base.add(20, 0, 0));
        buildVillage(sw, base.add(-20, 0, 0));
        buildNest(sw, base.add(0, 0, 20));
        sp.sendMessage(net.minecraft.text.Text.literal("§a3 структуры созданы рядом!"), false);
    }

    private static void buildOutpost(ServerWorld sw, BlockPos base) {
        for (int x = -7; x <= 7; x++) for (int z = -7; z <= 7; z++) {
            if (Math.abs(x) == 7 || Math.abs(z) == 7) {
                for (int y = 0; y < 4; y++) {
                    sw.setBlockState(base.add(x, y, z), Blocks.STONE_BRICKS.getDefaultState());
                }
            } else {
                sw.setBlockState(base.add(x, 0, z), Blocks.STONE_BRICKS.getDefaultState());
            }
        }
        for (int i = 0; i < 3; i++) {
            var soldier = ModEntities.SOLDIER.create(sw);
            if (soldier != null) {
                soldier.refreshPositionAndAngles(base.getX() + i, base.getY() + 1, base.getZ(), 0, 0);
                sw.spawnEntity(soldier);
            }
        }
        var cleaner = ModEntities.CLEANER.create(sw);
        if (cleaner != null) {
            cleaner.refreshPositionAndAngles(base.getX(), base.getY() + 1, base.getZ() + 2, 0, 0);
            sw.spawnEntity(cleaner);
        }
    }

    private static void buildVillage(ServerWorld sw, BlockPos base) {
        for (int x = -5; x <= 5; x++) for (int z = -5; z <= 5; z++) {
            sw.setBlockState(base.add(x, 0, z), Blocks.GRASS_BLOCK.getDefaultState());
        }
        sw.setBlockState(base.add(0, 1, 0), Blocks.OAK_PLANKS.getDefaultState());
    }

    private static void buildNest(ServerWorld sw, BlockPos base) {
        for (int x = -6; x <= 6; x++) for (int z = -6; z <= 6; z++) {
            sw.setBlockState(base.add(x, 0, z), ModBlocks.INFESTED_BIOMASS.getDefaultState());
        }
        sw.setBlockState(base.add(0, 1, 0), ModBlocks.PARASITE_COCOON.getDefaultState());
        sw.setBlockState(base.add(2, 1, 2), ModBlocks.HIVE_TUNNEL_NODE.getDefaultState());
    }
}
