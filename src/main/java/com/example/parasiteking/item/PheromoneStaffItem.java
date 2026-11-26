package com.example.parasiteking.item;

import com.example.parasiteking.entity.ParasiteAllyEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public class PheromoneStaffItem extends Item {
    public PheromoneStaffItem(Settings s) { super(s); }
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity sp) {
            boolean guard = sp.isSneaking();
            Box box = new Box(sp.getX() - 40, sp.getY() - 16, sp.getZ() - 40,
                    sp.getX() + 40, sp.getY() + 16, sp.getZ() + 40);
            for (var ally : world.getEntitiesByClass(ParasiteAllyEntity.class, box, e -> true)) {
                ally.setGuarding(guard);
            }
            sp.sendMessage(net.minecraft.text.Text.literal("§cРежим роя: " + (guard ? "Охранять" : "Следовать")), true);
        }
        return TypedActionResult.success(user.getStackInHand(hand));
    }
}
