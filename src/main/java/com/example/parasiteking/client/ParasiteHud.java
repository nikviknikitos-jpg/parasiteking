package com.example.parasiteking.client;

import com.example.parasiteking.progress.ParasiteProgress;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class ParasiteHud implements HudRenderCallback {
    private int ticks = 0;

    @Override
    public void onHudRender(DrawContext context, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        ticks++;
        if (!ParasiteProgress.isInfected(mc.player)) {
            if (ticks < 1200) {
                context.drawCenteredTextWithShadow(mc.textRenderer,
                        net.minecraft.text.Text.literal("§c[Нажми O (Щ) — впустить Личинку. Или выживай за людей!]"),
                        context.getScaledWindowWidth() / 2, 40, 0xFFFFFF);
            }
            return;
        }
        int stage = ParasiteProgress.getStage(mc.player);
        int biomass = ParasiteProgress.getBiomass(mc.player);
        context.drawText(mc.textRenderer, net.minecraft.text.Text.literal(
                "§4Стадия: " + stage + " | Биомасса: " + biomass), 10, 10, 0xFFFFFF, true);
    }
}
