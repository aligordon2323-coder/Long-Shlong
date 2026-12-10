package com.example.longerwater.mixin;

import com.example.longerwater.LongerWater;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LiquidBlock.class)
public class LiquidBlockMixin {
	@Inject(method = "getFluidState", at = @At("HEAD"), cancellable = true)
	private void longerwater$loadBoost(BlockState state, CallbackInfoReturnable<FluidState> cir) {
		if (!state.is(Blocks.WATER)) {
			return;
		}

		int boost = state.getValue(LiquidBlock.LEVEL) - 8;
		if (boost > 0 && boost <= LongerWater.EXTRA) {
			cir.setReturnValue(Fluids.FLOWING_WATER.getFlowing(7, false).setValue(LongerWater.BOOST, boost));
		}
	}
}
