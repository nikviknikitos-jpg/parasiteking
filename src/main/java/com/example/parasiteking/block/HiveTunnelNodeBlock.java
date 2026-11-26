package com.example.parasiteking.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class HiveTunnelNodeBlock extends Block {
    public HiveTunnelNodeBlock(Settings s) { super(s); }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player,
                              Hand hand, BlockHitResult hit) {
        if (!world.isClient && player instanceof ServerPlayerEntity sp && world instanceof ServerWorld sw) {
            sp.requestTeleport(pos.getX() + 0.5, pos.getY() - 12, pos.getZ() + 0.5);
            sw.spawnParticles(net.minecraft.particle.ParticleTypes.PORTAL,
                    sp.getX(), sp.getY() + 1, sp.getZ(), 40, 1, 1, 1, 0.05);
            return ActionResult.SUCCESS;
        }
        return ActionResult.SUCCESS;
    }
}
