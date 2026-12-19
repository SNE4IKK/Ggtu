package com.local.ggtutexfix.mixin;

import com.mojang.blaze3d.platform.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GlStateManager.class)
public abstract class GlStateManagerMixin {
    @Inject(method = "_bindTexture", at = @At("HEAD"), cancellable = true)
    private static void ggtutexfix$allowExtraTextureUnits(int texture, CallbackInfo ci) {
        int unit = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE) - GL13.GL_TEXTURE0;
        if (unit >= 12) {
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture);
            ci.cancel();
        }
    }
}
