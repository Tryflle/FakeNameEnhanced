package com.github.tryflle.fakenameenhanced.mixin;

import com.github.tryflle.fakenameenhanced.util.NameUtil;
import net.minecraft.client.render.TextRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = TextRenderer.class, priority = 100)
class TextRendererMixin {

    @ModifyVariable(method = "drawLayer", at = @At("HEAD"), argsOnly = true)
    private String modifyRenderStringAtPos(String text) {
        return NameUtil.INSTANCE.replaceString(text);
    }

    @ModifyVariable(method = "getWidth", at = @At("HEAD"), argsOnly = true)
    private String modifyGetStringWidth(String text) {
        return NameUtil.INSTANCE.replaceString(text);
    }
}