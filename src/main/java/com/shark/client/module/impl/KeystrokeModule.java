package com.shark.client.module.impl;

import com.shark.client.module.Category;
import com.shark.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.font.TextRenderer;

public class KeystrokeModule extends Module {
    public KeystrokeModule() {
        super("Keystroke", Category.HUD);
    }

    public void render(DrawContext ctx, MinecraftClient mc, int x, int y) {
        if (mc.player == null || mc.options == null) return;

        boolean w = mc.options.forwardKey.isPressed();
        boolean a = mc.options.leftKey.isPressed();
        boolean s = mc.options.backKey.isPressed();
        boolean d = mc.options.rightKey.isPressed();
        boolean lmb = mc.options.attackKey.isPressed();
        boolean rmb = mc.options.useKey.isPressed();

        int box = 14; // ukuran kecil
        int gap = 2;
        int active = 0xFF00E5FF;
        int idle = 0xAA1E1E1E;
        int textCol = 0xFFFFFFFF;

        TextRenderer tr = mc.textRenderer;

        // W di atas S
        drawKey(ctx, tr, "W", x + box + gap, y, box, w ? active : idle, textCol);

        // A S D
        int row2 = y + box + gap;
        drawKey(ctx, tr, "A", x, row2, box, a ? active : idle, textCol);
        drawKey(ctx, tr, "S", x + box + gap, row2, box, s ? active : idle, textCol);
        drawKey(ctx, tr, "D", x + (box + gap) * 2, row2, box, d ? active : idle, textCol);

        // L R
        int row3 = row2 + box + gap;
        drawKey(ctx, tr, "L", x, row3, box, lmb ? active : idle, textCol);
        drawKey(ctx, tr, "R", x + box + gap, row3, box, rmb ? active : idle, textCol);
    }

    private void drawKey(DrawContext ctx, TextRenderer tr, String label,
                         int x, int y, int size, int bg, int fg) {
        ctx.fill(x, y, x + size, y + size, bg);
        int tw = tr.getWidth(label);
        ctx.drawText(tr, label, x + (size - tw) / 2,
                y + (size - 8) / 2, fg, false);
    }
}
