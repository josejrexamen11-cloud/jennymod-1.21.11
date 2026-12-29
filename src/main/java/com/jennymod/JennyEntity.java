package com.jennymod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class JennyEntity extends PathAwareEntity {
    public JennyEntity(EntityType<? extends PathAwareEntity> entityType, World world) {
        super(entityType, world);
        setCustomName(Text.literal("Jenny"));
        setCustomNameVisible(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, 20.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void initGoals() {
        // Basic ambient behavior; companion goals will be added in the next milestone.
        super.initGoals();
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!getEntityWorld().isClient()) {
            player.sendMessage(Text.literal("Jenny: Hello! Companion features are being built."), false);
        }
        return ActionResult.SUCCESS;
    }
}
