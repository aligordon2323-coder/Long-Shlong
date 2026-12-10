package dev.movablewater.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

/**
 * Vanilla water has the DESTROY push reaction, so pistons simply wipe it out.
 * Report NORMAL for water *source* blocks instead, so the piston structure
 * resolver treats them like any other pushable block and carries them along.
 *
 * Flowing water (level > 0) keeps vanilla behavior (destroyed).
 */
@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {

	@Inject(method = "getPistonPushReaction", at = @At("RETURN"), cancellable = true)
	private void movablewater$pushWaterSources(CallbackInfoReturnable<PushReaction> cir) {
		BlockState self = (BlockState) (Object) this;
		if (self.is(Blocks.WATER) && self.getValue(LiquidBlock.LEVEL) == 0) {
			cir.setReturnValue(PushReaction.NORMAL);
		}
	}
}
