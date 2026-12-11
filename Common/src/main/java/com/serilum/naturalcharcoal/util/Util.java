package com.serilum.naturalcharcoal.util;

import com.serilum.collective.functions.CompareBlockFunctions;
import com.serilum.naturalcharcoal.config.ConfigHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class Util {
	public static void dropCharcoalFromBurnedLog(Level level, BlockPos pos) {
		Block block = level.getBlockState(pos).getBlock();
		if (!CompareBlockFunctions.isTreeLog(block)) {
			return;
		}

		if (Math.random() > ConfigHandler.burnedLogBecomesCharcoalChance) {
			return;
		}

		level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, new ItemStack(Items.CHARCOAL, ConfigHandler.charcoalDropAmount)));
	}
}
