package com.shark.client.mixin;

import com.shark.client.module.ModuleManager;
import com.shark.client.module.impl.CpsCounterModule;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void onClick(long window, int button, int action, int mods, CallbackInfo ci) {
        if (action != 1) return; // 1 = GLFW_PRESS
        var mod = ModuleManager.INSTANCE.get("CPS");
        if (mod instanceof CpsCounterModule cps && cps.isEnabled()) {
            if (button == 0) cps.onLeftClick();
            else if (button == 1) cps.onRightClick();
        }
    }
}
