package com.example.parasiteking.client;

import com.example.parasiteking.entity.ModEntities;
import com.example.parasiteking.network.ParasiteNetworking;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class ParasiteKingClient implements ClientModInitializer {
    public static KeyBinding KEY_INFECT;
    public static KeyBinding KEY_ACID;
    public static KeyBinding KEY_SWARM;
    public static KeyBinding KEY_DASH;
    public static KeyBinding KEY_DISGUISE;
    public static KeyBinding KEY_TRANSFORM;

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.LARVA, ctx -> new MobEntityRenderer<com.example.parasiteking.entity.LarvaEntity, BipedEntityModel<com.example.parasiteking.entity.LarvaEntity>>(
                ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 0.6f) {
            @Override public Identifier getTexture(com.example.parasiteking.entity.LarvaEntity e) {
                return new Identifier("parasiteking", "textures/entity/larva.png");
            }
        });
        EntityRendererRegistry.register(ModEntities.SPITTER, ctx -> new MobEntityRenderer<com.example.parasiteking.entity.SpitterEntity, BipedEntityModel<com.example.parasiteking.entity.SpitterEntity>>(
                ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 0.7f) {
            @Override public Identifier getTexture(com.example.parasiteking.entity.SpitterEntity e) {
                return new Identifier("parasiteking", "textures/entity/spitter.png");
            }
        });
        EntityRendererRegistry.register(ModEntities.JUGGERNAUT, ctx -> new MobEntityRenderer<com.example.parasiteking.entity.JuggernautEntity, BipedEntityModel<com.example.parasiteking.entity.JuggernautEntity>>(
                ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 1.4f) {
            @Override public Identifier getTexture(com.example.parasiteking.entity.JuggernautEntity e) {
                return new Identifier("parasiteking", "textures/entity/juggernaut.png");
            }
        });
        EntityRendererRegistry.register(ModEntities.MUTANT_PARASITE, ctx -> new MobEntityRenderer<com.example.parasiteking.entity.MutantParasiteEntity, BipedEntityModel<com.example.parasiteking.entity.MutantParasiteEntity>>(
                ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 0.7f) {
            @Override public Identifier getTexture(com.example.parasiteking.entity.MutantParasiteEntity e) {
                return new Identifier("parasiteking", "textures/entity/mutant.png");
            }
        });
        EntityRendererRegistry.register(ModEntities.SOLDIER, ctx -> new MobEntityRenderer<com.example.parasiteking.entity.SoldierEntity, BipedEntityModel<com.example.parasiteking.entity.SoldierEntity>>(
                ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 0.6f) {
            @Override public Identifier getTexture(com.example.parasiteking.entity.SoldierEntity e) {
                return new Identifier("parasiteking", "textures/entity/soldier.png");
            }
        });
        EntityRendererRegistry.register(ModEntities.CLEANER, ctx -> new MobEntityRenderer<com.example.parasiteking.entity.CleanerEntity, BipedEntityModel<com.example.parasiteking.entity.CleanerEntity>>(
                ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER)), 0.6f) {
            @Override public Identifier getTexture(com.example.parasiteking.entity.CleanerEntity e) {
                return new Identifier("parasiteking", "textures/entity/cleaner.png");
            }
        });

        KEY_INFECT = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.parasiteking.infect",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_O, "category.parasiteking"));
        KEY_ACID = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.parasiteking.acid",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Z, "category.parasiteking"));
        KEY_SWARM = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.parasiteking.swarm",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_X, "category.parasiteking"));
        KEY_DASH = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.parasiteking.dash",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, "category.parasiteking"));
        KEY_DISGUISE = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.parasiteking.disguise",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, "category.parasiteking"));
        KEY_TRANSFORM = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.parasiteking.transform",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V, "category.parasiteking"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (KEY_INFECT.wasPressed()) {
                ClientPlayNetworking.send(ParasiteNetworking.SELECT_LARVA, net.fabricmc.fabric.api.networking.v1.PacketByteBufs.create());
            }
        });

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof InventoryScreen inv) {
                                int x = (inv.width - 176) / 2 + 128;
                int y = inv.height / 2 - 22;
                net.fabricmc.fabric.api.client.screen.v1.Screens.getButtons(inv).add(net.minecraft.client.gui.widget.ButtonWidget.builder(
                        net.minecraft.text.Text.literal("§4☠"),
                        b -> client.setScreen(new EvolutionScreen()))
                        .dimensions(x, y, 20, 18).build());
            }
        });

        HudRenderCallback.EVENT.register(new ParasiteHud());
    }
}
