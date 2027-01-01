package com.example.client.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleEngine.class)
public class NoParticlesMixin {
    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void skip(Particle particle, CallbackInfo ci) {
        ci.cancel();
    }
}
