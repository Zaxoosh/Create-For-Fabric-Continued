package io.github.fabricators_of_create.porting_lib_ufo.data;

import com.mojang.serialization.JsonOps;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.client.renderer.texture.atlas.SpriteSources;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * <p>Data provider for atlas configuration files.<br>
 * An atlas configuration is bound to a specific texture atlas such as the {@code minecraft:blocks} atlas and
 * allows adding additional textures to the atlas by adding {@link SpriteSource}s to the configuration.</p>
 * <p>See {@link SpriteSources} for the available sources and the constants in this class for the
 * atlases used in vanilla Minecraft</p>
 */
public abstract class SpriteSourceProvider extends JsonCodecProvider<List<SpriteSource>> {
	protected static final Identifier BLOCKS_ATLAS = Identifier.parse("blocks");
	protected static final Identifier BANNER_PATTERNS_ATLAS = Identifier.parse("banner_patterns");
	protected static final Identifier BEDS_ATLAS = Identifier.parse("beds");
	protected static final Identifier CHESTS_ATLAS = Identifier.parse("chests");
	protected static final Identifier SHIELD_PATTERNS_ATLAS = Identifier.parse("shield_patterns");
	protected static final Identifier SHULKER_BOXES_ATLAS = Identifier.parse("shulker_boxes");
	protected static final Identifier SIGNS_ATLAS = Identifier.parse("signs");
	protected static final Identifier MOB_EFFECTS_ATLAS = Identifier.parse("mob_effects");
	protected static final Identifier PAINTINGS_ATLAS = Identifier.parse("paintings");
	protected static final Identifier PARTICLES_ATLAS = Identifier.parse("particles");

	private final Map<Identifier, SourceList> atlases = new HashMap<>();

	public SpriteSourceProvider(PackOutput output, String modid) {
		super(output, modid, JsonOps.INSTANCE, PackType.CLIENT_RESOURCES, "atlases", SpriteSources.FILE_CODEC, Map.of());
	}

	@Override
	protected final void gather(BiConsumer<Identifier, List<SpriteSource>> consumer) {
		addSources();
		atlases.forEach((atlas, srcList) -> consumer.accept(atlas, srcList.sources));
	}

	protected abstract void addSources();

	/**
	 * Get or create a {@link SourceList} for the given atlas
	 * @param atlas The texture atlas the sources should be added to, see constants at the top for the format
	 *              and the vanilla atlases
	 * @return an existing {@code SourceList} for the given atlas or a new one if not present yet
	 */
	protected final SourceList atlas(Identifier atlas) {
		return atlases.computeIfAbsent(atlas, $ -> new SourceList());
	}

	protected static final class SourceList {
		private final List<SpriteSource> sources = new ArrayList<>();

		/**
		 * Add the given {@link SpriteSource} to this atlas configuration
		 * @param source The {@code SpriteSource} to be added
		 */
		public SourceList addSource(SpriteSource source) {
			sources.add(source);
			return this;
		}
	}
}
