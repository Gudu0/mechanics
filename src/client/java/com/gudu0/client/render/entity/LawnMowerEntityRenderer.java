package com.gudu0.client.render.entity;
// src/client/java/com/gudu0/client/render/entity/LawnMowerEntityRenderer.java
import com.gudu0.client.model.LawnMowerEntityModel;
import com.gudu0.entities.LawnMowerEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class LawnMowerEntityRenderer extends MobEntityRenderer<LawnMowerEntity, LawnMowerEntityModel> {
    private static final Identifier TEXTURE = Identifier.of("mechanics", "textures/entity/lawn_mower.png");

    public LawnMowerEntityRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new LawnMowerEntityModel(ctx.getPart(ModModelLayers.LAWN_MOWER)), 0.5f); // 0.5f = shadow size
    }

    @Override
    public Identifier getTexture(LawnMowerEntity entity) {
        return TEXTURE;
    }
}