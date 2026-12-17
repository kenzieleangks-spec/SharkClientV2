package com.shark.client;

import com.shark.client.gui.ClickGui;
import com.shark.client.gui.SharkSplashScreen;
import com.shark.client.hud.HudRenderer;
import com.shark.client.module.Module;
import com.shark.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SharkClientMod implements ClientModInitializer {
    public static KeyBinding openGuiKey;
    private static boolean splashShown = false;

    @Override
    public void onInitializeClient() {
        ModuleManager.INSTANCE.init();
        HudRenderer.register();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.sharkclient.gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.sharkclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Splash screen sekali di awal
            if (!splashShown && client.currentScreen instanceof TitleScreen) {
                splashShown = true;
                client.setScreen(new SharkSplashScreen());
            }

            // Buka ClickGUI pakai Right Shift
            while (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGui());
            }

            // Tick semua module
            for (Module m : ModuleManager.INSTANCE.getModules()) {
                m.onTick();
            }
        });

        System.out.println("[SharkClient] Loaded!");
    }
}
