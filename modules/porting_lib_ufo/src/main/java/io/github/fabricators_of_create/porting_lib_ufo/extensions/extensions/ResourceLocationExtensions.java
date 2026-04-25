package io.github.fabricators_of_create.porting_lib_ufo.extensions.extensions;

import net.minecraft.resources.Identifier;

public interface ResourceLocationExtensions {
	default int compareNamespaced(Identifier o) {
		throw new RuntimeException("this should be overridden via mixin. what?");
	}
}
