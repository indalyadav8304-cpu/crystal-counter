package com.example.client.mixin;

import com.example.client.CrystalCounter;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class CrystalHitMixin {
    @Inject(method = "attack", at = @At("TAIL"))
    private void countHit(Player player, Entity target, CallbackInfo ci) {
        if (target instanceof EndCrystal) CrystalCounter.onHit();
    }
}
