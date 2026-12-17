package com.shark.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public class SharkSplashScreen extends Screen {
    private static final long START = Util.getMeasuringTimeMs();
    private static final long DURATION = 2500;

    public SharkSplashScreen() {
        super(Text.literal("Shark Client"));
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(
            Text.literal("Enter"),
            b -> enterGame()
        ).dimensions(width / 2 - 40, height - 60, 80, 20).build());
    }

    private void enterGame() {
        if (client != null) {
            client.setScreen(new TitleScreen());
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0xFF0B0F14);
        ctx.fill(width / 2 - 120, height / 2 - 1, width / 2 + 120, height / 2 + 1, 0xFF00E5FF);

        int titleW = textRenderer.getWidth("SHARK CLIENT");
        ctx.drawText(textRenderer, "SHARK CLIENT",
            width / 2 - titleW / 2, height / 2 - 40,
            0xFF00E5FF, true);

        String ver = "v1.0.0 • Fabric 1.21";
        int verW = textRenderer.getWidth(ver);
        ctx.drawText(textRenderer, ver,
            width / 2 - verW / 2, height / 2 + 10,
            0xFFAAAAAA, true);

        long elapsed = Util.getMeasuringTimeMs() - START;
        float progress = Math.min(1f, elapsed / (float) DURATION);
        int barW = 200;
        int barX = width / 2 - barW / 2;
        int barY = height / 2 + 40;
        ctx.fill(barX, barY, barX + barW, barY + 6, 0xFF1E1E1E);
        ctx.fill(barX, barY, barX + (int)(barW * progress), barY + 6, 0xFF00E5FF);

        super.render(ctx, mouseX, mouseY, delta);

        if (elapsed > DURATION) enterGame();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
