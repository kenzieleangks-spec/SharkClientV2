package com.shark.client.mixin;

import com.shark.client.module.ModuleManager;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapTextureManager.class)
public class LightmapMixin {
    @Inject(method = "getBrightness", at = @At("HEAD"), cancellable = true)
    private static void forceBright(CallbackInfoReturnable<Float> cir) {
        var m = ModuleManager.INSTANCE.get("FullBright");
        if (m != null && m.isEnabled()) {
            cir.setReturnValue(1.0f);
        }
    }
}
