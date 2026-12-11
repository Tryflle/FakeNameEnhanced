package com.github.tryflle.fakenameenhanced.mixin;

import com.github.tryflle.fakenameenhanced.util.NameUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "org.polyfrost.compose.mc.McFontQueue", remap = false)
public abstract class McFontQueueMixin {

    @ModifyVariable(
        method = {
            "measureTextWidth(Ljava/lang/String;F)F",
            "measureTextWidth(Ljava/lang/String;FZ)F"
        },
        at = @At("HEAD"),
        argsOnly = true,
        require = 0
    )
    private String modifyMeasureTextWidth(String text) {
        return NameUtil.INSTANCE.replaceString(text);
    }
}
