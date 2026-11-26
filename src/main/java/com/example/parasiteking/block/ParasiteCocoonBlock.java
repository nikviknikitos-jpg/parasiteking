package com.example.parasiteking.block;

import com.example.parasiteking.entity.ModEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ParasiteCocoonBlock extends Block {
    public ParasiteCocoonBlock(Settings s) { super(s); }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        if (!world.isClient && world instanceof ServerWorld sw) {
            for (int i = 0; i < 3; i++) {
                var l = ModEntities.LARVA.create(sw);
                if (l != null) {
                    l.refreshPositionAndAngles(pos.getX() + 0.5 + i, pos.getY() + 1, pos.getZ() + 0.5, 0, 0);
                    sw.spawnEntity(l);
                }
            }
        }
    }
}
