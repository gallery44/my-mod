/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.butter.met.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.item.Item;

import net.butter.met.item.CrownItem;
import net.butter.met.item.BytturItem;
import net.butter.met.ButterMod;

public class ButterModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(ButterMod.MODID);
	public static final DeferredItem<Item> BUTTER_SPAWN_EGG;
	public static final DeferredItem<Item> CROWN_HELMET;
	public static final DeferredItem<Item> BYTTUR;
	static {
		BUTTER_SPAWN_EGG = REGISTRY.register("butter_spawn_egg", () -> new DeferredSpawnEggItem(ButterModEntities.BUTTER, -1, -1, new Item.Properties()));
		CROWN_HELMET = REGISTRY.register("crown_helmet", CrownItem.Helmet::new);
		BYTTUR = REGISTRY.register("byttur", BytturItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}