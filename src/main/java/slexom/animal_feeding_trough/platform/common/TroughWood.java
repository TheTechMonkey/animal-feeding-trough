package slexom.animal_feeding_trough.platform.common;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.material.MapColor;

import java.util.List;

/** A wood type with its own trough. Idea from More Feeding Trough Variants by pnku (MIT). */
public record TroughWood(String name, boolean cluttered, MapColor color, ResourceKey<BlockSoundSet> sound, boolean burns) {
	public static final List<TroughWood> ALL = List.of(
			new TroughWood("oak", false, MapColor.WOOD, BlockSoundSets.WOOD, true),
			new TroughWood("spruce", false, MapColor.PODZOL, BlockSoundSets.WOOD, true),
			new TroughWood("birch", false, MapColor.SAND, BlockSoundSets.WOOD, true),
			new TroughWood("jungle", false, MapColor.DIRT, BlockSoundSets.WOOD, true),
			new TroughWood("acacia", false, MapColor.COLOR_ORANGE, BlockSoundSets.WOOD, true),
			new TroughWood("dark_oak", false, MapColor.COLOR_BROWN, BlockSoundSets.WOOD, true),
			new TroughWood("mangrove", false, MapColor.COLOR_RED, BlockSoundSets.WOOD, true),
			new TroughWood("cherry", false, MapColor.TERRACOTTA_WHITE, BlockSoundSets.CHERRY_WOOD, true),
			new TroughWood("pale_oak", false, MapColor.QUARTZ, BlockSoundSets.WOOD, true),
			new TroughWood("poplar", false, MapColor.SAND, BlockSoundSets.WOOD, true),
			new TroughWood("bamboo", false, MapColor.COLOR_YELLOW, BlockSoundSets.BAMBOO_WOOD, true),
			new TroughWood("crimson", false, MapColor.CRIMSON_STEM, BlockSoundSets.NETHER_WOOD, false),
			new TroughWood("warped", false, MapColor.WARPED_STEM, BlockSoundSets.NETHER_WOOD, false),
			new TroughWood("willow", true, MapColor.COLOR_GREEN, BlockSoundSets.WOOD, true),
			new TroughWood("flowering_willow", true, MapColor.COLOR_GREEN, BlockSoundSets.WOOD, true),
			new TroughWood("poplar", true, MapColor.SAND, BlockSoundSets.WOOD, true),
			new TroughWood("flowering_poplar", true, MapColor.SAND, BlockSoundSets.WOOD, true),
			new TroughWood("crabapple", true, MapColor.COLOR_BROWN, BlockSoundSets.WOOD, true),
			new TroughWood("flowering_crabapple", true, MapColor.COLOR_BROWN, BlockSoundSets.WOOD, true),
			new TroughWood("sycamore", true, MapColor.WOOD, BlockSoundSets.WOOD, true),
			new TroughWood("fluorescent_maple", true, MapColor.COLOR_ORANGE, BlockSoundSets.WOOD, true),
			new TroughWood("blue_mushroom", true, MapColor.COLOR_BLUE, BlockSoundSets.WOOD, true),
			new TroughWood("red_mushroom", true, MapColor.COLOR_RED, BlockSoundSets.WOOD, true)
	);

	public String troughId() {
		return (cluttered ? "cluttered_" : "") + name + "_feeding_trough";
	}
}
