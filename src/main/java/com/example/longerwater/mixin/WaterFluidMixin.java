package com.example.longerwater.mixin;

import com.example.longerwater.LongerWater;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WaterFluid.class)
public class WaterFluidMixin {
	// Block levels 9 and up are normally unused for water, so boosted water is saved there.
	@Inject(method = "createLegacyBlock", at = @At("RETURN"), cancellable = true)
	private void longerwater$saveBoost(FluidState fluidState, CallbackInfoReturnable<BlockState> cir) {
		int boost = fluidState.getValueOrElse(LongerWater.BOOST, 0);
		if (boost > 0) {
			cir.setReturnValue(cir.getReturnValue().setValue(LiquidBlock.LEVEL, 8 + boost));
		}
	}
}
