package com.jennymod.client;

import com.jennymod.JennyMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class JennyModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(JennyMod.JENNY, JennyEntityRenderer::new);
    }
}
