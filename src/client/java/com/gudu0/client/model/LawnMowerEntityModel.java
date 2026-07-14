package com.gudu0.client.model;
// src/client/java/com/gudu0/client/model/LawnMowerEntityModel.java

import com.gudu0.entities.LawnMowerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;

import java.util.List;
import java.util.Map;

// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class LawnMowerEntityModel extends EntityModel<LawnMowerEntity> {
	private ModelPart LawnMower = new ModelPart(List.of(), Map.of());
	private ModelPart Wheels = new ModelPart(List.of(), Map.of());
	private ModelPart Chassis = new ModelPart(List.of(), Map.of());
	private ModelPart bb_main = new ModelPart(List.of(), Map.of());

	public LawnMowerEntityModel(ModelPart root) {
		this.LawnMower = root.getChild("LawnMower");
		this.Wheels = this.LawnMower.getChild("Wheels");
		this.Chassis = this.LawnMower.getChild("Chassis");
		this.bb_main = root.getChild("bb_main");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData LawnMower = modelPartData.addChild("LawnMower", ModelPartBuilder.create(), ModelTransform.of(4.0F, 22.0F, 4.0F, 0.0F, -1.5708F, 0.0F));

		ModelPartData Wheels = LawnMower.addChild("Wheels", ModelPartBuilder.create().uv(0, 18).cuboid(13.0F, -1.0F, 12.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(4, 18).cuboid(4.0F, -1.0F, 12.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(12, 18).cuboid(13.0F, -1.0F, 3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(8, 18).cuboid(4.0F, -1.0F, 3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-13.0F, 2.0F, -5.0F));

		ModelPartData Chassis = LawnMower.addChild("Chassis", ModelPartBuilder.create().uv(0, 0).cuboid(-9.0F, 0.0F, -1.0F, 10.0F, 1.0F, 8.0F, new Dilation(0.0F))
		.uv(0, 9).cuboid(-8.0F, -1.0F, -1.0F, 9.0F, 1.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData bb_main = modelPartData.addChild("bb_main", ModelPartBuilder.create().uv(2, 1).cuboid(1.0F, -4.0F, 4.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(LawnMowerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
		LawnMower.render(matrices, vertices, light, overlay, color);
		bb_main.render(matrices, vertices, light, overlay, color);
	}
}