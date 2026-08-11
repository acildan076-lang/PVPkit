package com.example.pvpkit;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PvpKitMod implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("pvpkit");

    @Override
    public void onInitialize() {
        // Balta Kombo Savurma Efekti
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (!world.isClient() && entity instanceof LivingEntity target) {
                if (player.getStackInHand(hand).getItem() instanceof AxeItem) {
                    Vec3d boost = player.getRotationVector().multiply(1.2);
                    target.addVelocity(boost.x, 0.2, boost.z);
                }
            }
            return ActionResult.PASS;
        });

        LOGGER.info("PvpKit modu aktif!");
    }
}
