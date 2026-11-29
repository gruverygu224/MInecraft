package com.example.soulreaper;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class SoulReaperMod implements ModInitializer {
    public static final String MOD_ID = "soulreaper";

    @Override
    public void onInitialize() {
        ModItems.register();
        ModScreenHandlers.register();

        // ゾンビをプレイヤーが倒すと、50%で「ゾンビの魂の欠片」をドロップ
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (entity.getType() == EntityType.ZOMBIE
                    && source.getAttacker() instanceof ServerPlayerEntity
                    && entity.getWorld() instanceof ServerWorld world
                    && entity.getRandom().nextFloat() < 0.5f) {
                entity.dropStack(world, new ItemStack(ModItems.ZOMBIE_SOUL_FRAGMENT));
            }
        });
    }
}
