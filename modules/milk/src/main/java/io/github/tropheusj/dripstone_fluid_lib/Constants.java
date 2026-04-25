package io.github.tropheusj.dripstone_fluid_lib;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.jetbrains.annotations.ApiStatus.Internal;

import com.google.common.collect.ImmutableList;

import net.minecraft.resources.Identifier;

public class Constants {
	public static final List<Identifier> DRIP_HANG = ImmutableList.of(Identifier.fromNamespaceAndPath("minecraft", "drip_hang"));
	public static final List<Identifier> DRIP_FALL = ImmutableList.of(Identifier.fromNamespaceAndPath("minecraft", "drip_fall"));
	public static final List<Identifier> SPLASH = ImmutableList.of(
			Identifier.fromNamespaceAndPath("dripstone_fluid_lib", "splash_0"),
			Identifier.fromNamespaceAndPath("dripstone_fluid_lib", "splash_1"),
			Identifier.fromNamespaceAndPath("dripstone_fluid_lib", "splash_2"),
			Identifier.fromNamespaceAndPath("dripstone_fluid_lib", "splash_3")
	);

	public static final Map<DripstoneInteractingFluid, ParticleTypeSet> FLUIDS_TO_PARTICLES = new HashMap<>();
	@Internal
	public static final Set<DripstoneInteractingFluid> TO_REGISTER = new HashSet<>();
}
