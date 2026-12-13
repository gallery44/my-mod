package net.butter.met.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.PigModel;

import net.butter.met.entity.ButterEntity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class ButterRenderer extends MobRenderer<ButterEntity, PigModel<ButterEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("butter:textures/entities/pig5.png");

	public ButterRenderer(EntityRendererProvider.Context context) {
		super(context, new PigModel<ButterEntity>(context.bakeLayer(ModelLayers.PIG)), 0.5f);
		this.addLayer(new RenderLayer<ButterEntity, PigModel<ButterEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = ResourceLocation.parse("butter:textures/entities/pig5.png");

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, ButterEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(LAYER_TEXTURE));
				this.getParentModel().renderToBuffer(poseStack, vertexConsumer, light, LivingEntityRenderer.getOverlayCoords(entity, 0));
			}
		});
		this.addLayer(new RenderLayer<ButterEntity, PigModel<ButterEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = ResourceLocation.parse("butter:textures/entities/temperate_pig5.png");

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, ButterEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(LAYER_TEXTURE));
				this.getParentModel().renderToBuffer(poseStack, vertexConsumer, light, LivingEntityRenderer.getOverlayCoords(entity, 0));
			}
		});
	}

	@Override
	protected void scale(ButterEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}

	@Override
	public ResourceLocation getTextureLocation(ButterEntity entity) {
		return entityTexture;
	}
}