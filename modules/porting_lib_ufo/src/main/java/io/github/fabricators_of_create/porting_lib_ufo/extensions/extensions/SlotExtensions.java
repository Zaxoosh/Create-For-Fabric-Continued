package io.github.fabricators_of_create.porting_lib_ufo.extensions.extensions;

import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;

public interface SlotExtensions {
	default Slot setBackground(Identifier atlas, Identifier sprite) {
		throw new RuntimeException("this should be overridden via mixin. what?");
	}

	default int getSlotIndex() {
		return 0;
	}
}
