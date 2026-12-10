package com.example.longerwater.mixin;

import com.example.longerwater.LongerWater;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.world.level.material.WaterFluid$Flowing")
public class WaterFlowingMixin {
	@Inject(method = "createFluidStateDefinition", at = @At("TAIL"))
	private void longerwater$addBoost(StateDefinition.Builder<Fluid, FluidState> builder, CallbackInfo ci) {
		builder.add(LongerWater.BOOST);
	}
}
