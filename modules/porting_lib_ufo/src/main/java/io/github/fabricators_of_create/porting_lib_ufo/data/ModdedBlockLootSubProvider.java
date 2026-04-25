package io.github.fabricators_of_create.porting_lib_ufo.data;

import java.util.Set;
import java.util.function.BiConsumer;

import com.google.common.collect.Sets;

import io.github.fabricators_of_create.porting_lib_ufo.PortingLibBase;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootTable.Builder;

public abstract class ModdedBlockLootSubProvider extends BlockLootSubProvider {
	protected ModdedBlockLootSubProvider(Set<Item> set, FeatureFlagSet featureFlagSet, HolderLookup.Provider prov) {
		super(set, featureFlagSet, prov);
	}
	

	@Override
	public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer) {
		this.generate();
		Set<Identifier> set = Sets.<Identifier>newHashSet();

		for(Block block : getKnownBlocks()) {
			ResourceKey<LootTable> Identifier = block.getLootTable();
			if (Identifier != BuiltInLootTables.EMPTY && set.add(Identifier.location())) {
				LootTable.Builder builder6 = map.remove(Identifier);
				if (builder6 == null) {
					throw new IllegalStateException(String.format("Missing loottable '%s' for '%s'", Identifier, BuiltInRegistries.BLOCK.getKey(block)));
				}

				biConsumer.accept(Identifier, builder6);
			}
		}

		if (!map.isEmpty()) {
			throw new IllegalStateException("Created block loot tables for non-blocks: " + map.keySet());
		}
	}

	protected Iterable<Block> getKnownBlocks() {
		return BuiltInRegistries.BLOCK;
	}
}
