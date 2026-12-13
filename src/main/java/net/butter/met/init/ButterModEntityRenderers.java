/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.butter.met.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.butter.met.client.renderer.ButterRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class ButterModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ButterModEntities.BUTTER.get(), ButterRenderer::new);
	}
}