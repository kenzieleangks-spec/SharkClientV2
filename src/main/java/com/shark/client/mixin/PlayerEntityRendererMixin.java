package com.shark.client.mixin;

import com.shark.client.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.player.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererMixin {

    @Inject(
        method = "hasLabel(Lnet/minecraft/entity/player/PlayerLikeEntity;D)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void forceLocalLabel(PlayerLikeEntity entity, double distance, CallbackInfoReturnable<Boolean> cir) {
        var mod = ModuleManager.INSTANCE.get("WhoAmI");
        if (mod == null || !mod.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && entity == mc.player) {
            cir.setReturnValue(true);
        }
    }
}
