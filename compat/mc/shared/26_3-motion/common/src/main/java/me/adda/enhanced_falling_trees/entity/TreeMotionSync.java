package me.adda.enhanced_falling_trees.entity;

import net.minecraft.world.entity.LivingEntity;

final class TreeMotionSync {
	private TreeMotionSync() {
	}

	static void markVelocityForSync(LivingEntity entity) {
		entity.syncVelocity = true;
	}
}
