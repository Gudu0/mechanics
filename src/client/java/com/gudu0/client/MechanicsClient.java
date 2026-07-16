package com.gudu0.client;
//src/client/java/com/gudu0/client/MechanicsClient.java
import com.gudu0.ModEntities;
import com.gudu0.ModScreenHandlers;
import com.gudu0.client.model.LawnMowerEntityModel;
import com.gudu0.client.render.entity.LawnMowerEntityRenderer;
import com.gudu0.client.render.entity.ModModelLayers;
import com.gudu0.client.screen.LawnMowerScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class MechanicsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(ModModelLayers.LAWN_MOWER, LawnMowerEntityModel::getTexturedModelData);
		EntityRendererRegistry.register(ModEntities.LAWN_MOWER, LawnMowerEntityRenderer::new);
		HandledScreens.register(ModScreenHandlers.LAWN_MOWER, LawnMowerScreen::new);
	}
}