package com.jozufozu.flywheel.util;

import net.minecraft.resources.Identifier;

public class ResourceUtil {

	public static Identifier subPath(Identifier root, String subPath) {
		return Identifier.fromNamespaceAndPath(root.getNamespace(), root.getPath() + subPath);
	}

	public static Identifier removePrefixUnchecked(Identifier full, String root) {
		return Identifier.fromNamespaceAndPath(full.getNamespace(), full.getPath()
				.substring(root.length()));
	}

	public static Identifier trim(Identifier loc, String prefix, String suffix) {
		String path = loc.getPath();
		return Identifier.fromNamespaceAndPath(loc.getNamespace(), path.substring(prefix.length(), path.length() - suffix.length()));
	}
}
