package com.example.parasiteking.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class EvolutionScreen extends Screen {
    public EvolutionScreen() { super(Text.literal("Древо Эволюции")); }

    @Override
    protected void init() {
        super.init();
        int cx = width / 2;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> this.close())
                .dimensions(cx - 40, height - 40, 80, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);
        context.fill(20, 20, width - 20, height - 20, 0xEE3A0A0A);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("§4§lДрево Эволюции Паразита"), width / 2, 30, 0xFFFFFF);
        context.drawText(textRenderer, Text.literal("§7(Всего узлов: 35 · 5 веток · 7 уровней)"),
                width / 2 - 100, 50, 0xAAAAAA, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
