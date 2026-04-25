package com.jozufozu.flywheel.core.source;

import javax.annotation.Nullable;

import net.minecraft.resources.Identifier;

/**
 * A minimal source file lookup function.
 */
@FunctionalInterface
public interface SourceFinder {

	@Nullable
	SourceFile findSource(Identifier name);
}
