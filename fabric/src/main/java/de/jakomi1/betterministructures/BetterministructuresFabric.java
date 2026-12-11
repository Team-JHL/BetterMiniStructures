package de.jakomi1.betterministructures;

import de.jakomi1.betterministructures.block.GraveStoneBlock;
import de.jakomi1.betterministructures.item.GraveKeyItem;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class BetterministructuresFabric implements ModInitializer {
    public static final Block GRAVE_STONE = new GraveStoneBlock();
    public static final Item GRAVE_STONE_ITEM = new BlockItem(GRAVE_STONE, new Item.Properties());
    public static final Item GRAVE_KEY = new GraveKeyItem();

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.BLOCK, id("grave_stone"), GRAVE_STONE);
        Registry.register(BuiltInRegistries.ITEM, id("grave_stone"), GRAVE_STONE_ITEM);
        Registry.register(BuiltInRegistries.ITEM, id("grave_key"), GRAVE_KEY);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(BetterministructuresMod.MODID, path);
    }
}
