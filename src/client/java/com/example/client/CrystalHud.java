package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class CrystalHud implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("modid", "crystal_counter"),
            (graphics, delta) -> graphics.drawString(
                Minecraft.getInstance().font,
                "Crystals/s: " + CrystalCounter.perSecond(),
                5, 5, 0xFFFFFFFF, true));
    }
}
