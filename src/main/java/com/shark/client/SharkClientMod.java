package com.shark.client;

import net.fabricmc.api.ClientModInitializer;

public class SharkClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[SharkClient] Loaded!");
    }
}
