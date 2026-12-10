package com.example.longerwater.mixin;

import com.example.longerwater.LongerWater;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FlowingFluid.class)
public class FlowingFluidMixin {
	@Shadow
	private static boolean canPassThroughWall(Direction direction, BlockGetter level, BlockPos sourcePos,
			BlockState sourceState, BlockPos targetPos, BlockState targetState) {
		throw new AssertionError();
	}

	/*
	 * "Strength" is how far water can still go. Vanilla: source 8, then 7, 6 ... 1.
	 * Here a source (or falling water) has 8 + EXTRA, and every block sideways
	 * still loses 1, so the flow always ends and always drains.
	 */
	@Inject(method = "getNewLiquid", at = @At("RETURN"), cancellable = true)
	private void longerwater$reachFurther(ServerLevel level, BlockPos pos, BlockState state,
			CallbackInfoReturnable<FluidState> cir) {
		if ((Object) this != Fluids.FLOWING_WATER && (Object) this != Fluids.WATER) {
			return;
		}

		FluidState result = cir.getReturnValue();
		// Leave new sources and falling water exactly as vanilla made them.
		if (!result.isEmpty() && (result.isSource() || result.getValue(FlowingFluid.FALLING))) {
			return;
		}

		int best = 0;
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			BlockPos neighborPos = pos.relative(direction);
			BlockState neighborState = level.getBlockState(neighborPos);
			FluidState neighbor = neighborState.getFluidState();
			// Same checks as vanilla, so water cannot leak through stairs, slabs and the like.
			if (!neighbor.is(FluidTags.WATER)
					|| !canPassThroughWall(direction, level, pos, state, neighborPos, neighborState)) {
				continue;
			}

			int strength;
			if (neighbor.isSource() || neighbor.getValue(FlowingFluid.FALLING)) {
				strength = 8 + LongerWater.EXTRA;
			} else {
				strength = neighbor.getAmount() + neighbor.getValueOrElse(LongerWater.BOOST, 0);
			}
			best = Math.max(best, strength);
		}

		int strength = best - 1;
		if (strength <= 0) {
			return;
		}

		int amount = Math.min(strength, 7);
		FluidState boosted = Fluids.FLOWING_WATER.getFlowing(amount, false)
				.setValue(LongerWater.BOOST, strength - amount);
		cir.setReturnValue(boosted);
	}
}
