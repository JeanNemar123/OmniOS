package com.omnios.client;

import com.omnios.block.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;

/** Client-only interaction handler; safe for dedicated servers. */
public final class OmniOSClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (!level.isClientSide()) {
                return InteractionResult.PASS;
            }

            var state = level.getBlockState(hit.getBlockPos());
            if (state.is(ModBlocks.OMNIOS_COMPUTER)) {
                net.minecraft.client.Minecraft.getInstance().gui
                        .setScreenAndShow(new OmniDesktopScreen());
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }
}
