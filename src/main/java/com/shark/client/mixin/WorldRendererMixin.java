package com.shark.client.mixin;

import com.shark.client.module.ModuleManager;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "drawBlockOutline", at = @At("HEAD"))
    private void onOutline(CallbackInfo ci) {
        var m = ModuleManager.INSTANCE.get("BlockOutline");
        if (m != null && m.isEnabled()) {
            // Placeholder untuk kustomisasi outline (warna biru muda 0xFF00BFFF)
        }
    }
}
