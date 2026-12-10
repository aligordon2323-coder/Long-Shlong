package com.example.longerwater;

import net.minecraft.world.level.block.state.properties.IntegerProperty;

public final class LongerWater {
	/** How many extra blocks water flows. Allowed: 1 to 7. */
	public static final int EXTRA = 3;

	/** Extra reach a flowing water block still has left. */
	public static final IntegerProperty BOOST = IntegerProperty.create("boost", 0, EXTRA);

	private LongerWater() {
	}
}
