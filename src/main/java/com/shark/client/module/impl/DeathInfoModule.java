package com.shark.client.module.impl;

import com.shark.client.module.Category;
import com.shark.client.module.Module;
import com.shark.client.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class DeathInfoModule extends Module {
    public DeathInfoModule() {
        super("DeathInfo", Category.HUD);
    }

    public static void onLocalDeath(double x, double y, double z) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        var mod = ModuleManager.INSTANCE.get("DeathInfo");
        if (mod == null || !mod.isEnabled()) return;

        Identifier dimId = mc.player.getWorld().getRegistryKey().getValue();
        String dimName;
        String extra = "";

        if (dimId.getPath().equals("the_nether")) {
            dimName = "§cNether";
            extra = " §7(OW: §e" + (int)(x * 8) + ", " + (int)(z * 8) + "§7)";
        } else if (dimId.getPath().equals("the_end")) {
            dimName = "§5The End";
        } else {
            dimName = "§aOverworld";
            extra = " §7(Nether: §e" + (int)(x / 8) + ", " + (int)(z / 8) + "§7)";
        }

        mc.player.sendMessage(
            Text.literal("§c[Death] §fKamu mati di §b" + dimName +
                " §fkoordinat §e" + (int)x + ", " + (int)y + ", " + (int)z + extra),
            false
        );
    }
}
