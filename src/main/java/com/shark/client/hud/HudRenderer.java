package com.shark.client.hud;

import com.shark.client.module.ModuleManager;
import com.shark.client.module.impl.*;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;

public class HudRenderer {
    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.options.debugEnabled) return;
            TextRenderer tr = mc.textRenderer;

            int x = 5, y = 5;

            // FPS
            FpsCounterModule fps = (FpsCounterModule) ModuleManager.INSTANCE.get("FPS");
            if (fps != null && fps.isEnabled()) {
                drawContext.drawText(tr, "FPS: " + mc.getCurrentFps(), x, y, 0xFFFFFFFF, true);
                y += 10;
            }

            // PING
            PingCounterModule ping = (PingCounterModule) ModuleManager.INSTANCE.get("PING");
            if (ping != null && ping.isEnabled() && mc.getNetworkHandler() != null) {
                var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                int latency = entry != null ? entry.getLatency() : 0;
                drawContext.drawText(tr, "PING: " + latency + "ms", x, y, 0xFFFFFFFF, true);
                y += 10;
            }

            // Coords
            CoordsModule coords = (CoordsModule) ModuleManager.INSTANCE.get("Coords");
            if (coords != null && coords.isEnabled()) {
                int px = (int) mc.player.getX();
                int py = (int) mc.player.getY();
                int pz = (int) mc.player.getZ();
                String dim = mc.player.getWorld().getRegistryKey().getValue().getPath();
                drawContext.drawText(tr, "XYZ: " + px + ", " + py + ", " + pz, x, y, 0xFFFFFFFF, true);
                y += 10;
                if (dim.contains("nether")) {
                    drawContext.drawText(tr, "OW: " + (px * 8) + ", " + (pz * 8), x, y, 0xFFFFAA00, true);
                    y += 10;
                } else if (dim.contains("overworld")) {
                    drawContext.drawText(tr, "Nether: " + (px / 8) + ", " + (pz / 8), x, y, 0xFFFFAA00, true);
                    y += 10;
                }
            }

            // Keystroke
            KeystrokeModule ks = (KeystrokeModule) ModuleManager.INSTANCE.get("Keystroke");
            if (ks != null && ks.isEnabled()) {
                ks.render(drawContext, mc, x, y);
                y += 14 * 3 + 2 * 2;
            }

            // ServerInfo
            ServerInfoModule si = (ServerInfoModule) ModuleManager.INSTANCE.get("ServerInfo");
            if (si != null && si.isEnabled()) {
                String server;
                if (mc.getCurrentServerEntry() != null) {
                    server = mc.getCurrentServerEntry().address;
                } else if (mc.isInSingleplayer()) {
                    server = "Singleplayer";
                } else {
                    server = "Unknown";
                }
                drawContext.drawText(tr, "Server: " + server, x, y, 0xFFFFFFFF, true);
                y += 10;
            }

            // CPS (tengah atas)
            CpsCounterModule cps = (CpsCounterModule) ModuleManager.INSTANCE.get("CPS");
            if (cps != null && cps.isEnabled()) {
                String text = "CPS: " + cps.getLeftCps() + " | " + cps.getRightCps();
                int w = tr.getWidth(text);
                int cx = (drawContext.getScaledWidth() - w) / 2;
                drawContext.drawText(tr, text, cx, 5, 0xFFFFFFFF, true);
            }
        });
    }
}
