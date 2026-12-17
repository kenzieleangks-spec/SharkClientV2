package com.shark.client.gui;

import com.shark.client.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ClickGui extends Screen {
    public ClickGui() {
        super(Text.literal("Shark Client"));
    }

    @Override
    protected void init() {
        int y = 50;
        for (var m : ModuleManager.INSTANCE.getModules()) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal(m.getName() + ": " + (m.isEnabled() ? "ON" : "OFF")),
                b -> {
                    m.toggle();
                    b.setMessage(Text.literal(m.getName() + ": " + (m.isEnabled() ? "ON" : "OFF")));
                }
            ).dimensions(width / 2 - 80, y, 160, 20).build());
            y += 24;
            if (y > height - 40) break;
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0xAA0B0F14);

        ctx.fill(0, 0, width, 32, 0xDD0B0F14);
        ctx.drawText(textRenderer, "SHARK CLIENT", 12, 12, 0xFF00E5FF, true);
        ctx.drawText(textRenderer, "Right Shift untuk tutup", width - 150, 12, 0xFF888888, true);

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
