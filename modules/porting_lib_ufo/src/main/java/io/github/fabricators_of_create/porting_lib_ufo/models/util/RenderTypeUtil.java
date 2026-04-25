package io.github.fabricators_of_create.porting_lib_ufo.models.util;

import com.google.common.collect.ImmutableMap;

import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public final class RenderTypeUtil {
	private static final ImmutableMap<Identifier, RenderType> RENDER_TYPES;

	@Nullable
	public static RenderType get(Identifier name) {
		return RENDER_TYPES.getOrDefault(name, null);
	}

	static {
		var renderTypes = new HashMap<Identifier, RenderType>();
		renderTypes.put(Identifier.parse("solid"), RenderType.solid());
		renderTypes.put(Identifier.parse("cutout"), RenderType.cutout());
		// Generally entity/item rendering shouldn't use mipmaps, so cutout_mipped has
		// them off by default. To enforce them, use cutout_mipped_all.
		renderTypes.put(Identifier.parse("cutout_mipped"), RenderType.cutoutMipped());
		renderTypes.put(Identifier.parse("cutout_mipped_all"), RenderType.cutoutMipped());
		renderTypes.put(Identifier.parse("translucent"), RenderType.translucent());
		renderTypes.put(Identifier.parse("tripwire"), RenderType.tripwire());
		RENDER_TYPES = ImmutableMap.copyOf(renderTypes);
	}
}
