package com.github.tryflle.fakenameenhanced.mixin;

import com.github.tryflle.fakenameenhanced.util.NameUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "org.polyfrost.compose.render.PolyTessellator", remap = false)
public abstract class PolyRendererMixin {

    @ModifyVariable(
        method = {
            "text(Ljava/lang/String;FFILorg/polyfrost/compose/render/PolyFont;FF)V",
            "textOutline(Ljava/lang/String;FFILorg/polyfrost/compose/render/PolyFont;F)V"
        },
        at = @At("HEAD"),
        argsOnly = true,
        require = 0
    )
    private String modifyPolyText(String text) {
        return NameUtil.INSTANCE.replaceString(text, true);
    }

    @ModifyVariable(
        method = {
            "mcText(Ljava/lang/String;FFIZFZ)V",
            "mcText(Ljava/lang/String;FFIZFZZ)V",
            "mcTextOutline(Ljava/lang/String;FFIIFZ)V",
            "mcTextOutline(Ljava/lang/String;FFIIFZZ)V",
            "mcTextLive(Ljava/lang/String;FFLkotlin/jvm/functions/Function0;ZFZ)V",
            "mcTextLive(Ljava/lang/String;FFLjava/util/function/IntSupplier;ZFZ)V"
        },
        at = @At("HEAD"),
        argsOnly = true,
        require = 0
    )
    private String modifyMcText(String text) {
        return NameUtil.INSTANCE.replaceString(text);
    }
}
