package com.github.tryflle.fakenameenhanced.mixin;

import com.github.tryflle.fakenameenhanced.util.NameUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "org.polyfrost.compose.backend.PolyText", remap = false)
public abstract class PolyTextMixin {

    @ModifyVariable(
        method = {
            "createParagraph-XGqx6AY(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/ui/text/PlatformParagraph;",
            "createParagraphIntrinsics(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/ui/text/ParagraphIntrinsics;"
        },
        at = @At("HEAD"),
        argsOnly = true,
        require = 0
    )
    private String modifyParagraphText(String text) {
        return NameUtil.INSTANCE.replaceString(text, true);
    }
}
