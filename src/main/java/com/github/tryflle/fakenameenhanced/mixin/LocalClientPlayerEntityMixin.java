package com.github.tryflle.fakenameenhanced.mixin;

import com.github.tryflle.fakenameenhanced.command.ClientCommands;
import net.minecraft.client.entity.living.player.LocalClientPlayerEntity;
import net.minecraft.server.command.source.CommandSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalClientPlayerEntity.class)
class LocalClientPlayerEntityMixin {

    @Inject(method = "sendChat", at = @At("HEAD"), cancellable = true)
    private void onSendChat(String message, CallbackInfo ci) {
        if (ClientCommands.INSTANCE.dispatch(message, (CommandSource) this)) {
            ci.cancel();
        }
    }
}
