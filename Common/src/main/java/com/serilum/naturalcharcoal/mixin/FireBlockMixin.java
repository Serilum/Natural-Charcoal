package com.serilum.naturalcharcoal.mixin;

import com.serilum.naturalcharcoal.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Surrogate;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FireBlock.class, priority = 1001)
public class FireBlockMixin {
	@Inject(method = {"checkBurnOut", "tryCatchFire"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z"))
	private void checkBurnOut(Level level, BlockPos pos, int chance, RandomSource random, int age, CallbackInfo ci) {
		Util.dropCharcoalFromBurnedLog(level, pos);
	}

	@Surrogate
	private void checkBurnOut(Level level, BlockPos pos, int chance, RandomSource random, int age, Direction face, CallbackInfo ci) {
		Util.dropCharcoalFromBurnedLog(level, pos);
	}
}
