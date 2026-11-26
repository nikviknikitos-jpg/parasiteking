package com.example.parasiteking.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class ParasiteAllyEntity extends PathAwareEntity {
    private boolean guarding = false;

    public ParasiteAllyEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        this.setPersistent();
    }

    public void setGuarding(boolean g) { this.guarding = g; }
    public boolean isGuarding() { return guarding; }
}
