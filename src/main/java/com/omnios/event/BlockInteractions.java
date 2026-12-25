package com.omnios.event;

import com.omnios.block.ModBlocks;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public final class BlockInteractions {
    private BlockInteractions() {}

    public static void initialize() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);

            if (state.is(ModBlocks.OMNIOS_COMPUTER)) {
                if (level.isClientSide()) return InteractionResult.PASS;
                if (!level.isClientSide()) {
                    int[] c = scan(level, pos, 24);
                    player.sendSystemMessage(Component.literal(
                        "§b[OmniOS] §fSystème prêt : " + c[0] + " écran(s), " + c[1]
                        + " récepteur(s), " + c[2] + " routeur(s), " + c[3] + " contrôleur(s)."
                    ));
                }
                return InteractionResult.SUCCESS;
            }

            if (isDisplay(state)) {
                toggle(level, pos, state);
                if (!level.isClientSide()) player.sendSystemMessage(Component.literal(
                    "§b[Omni Display] §fÉtat de l'écran modifié."
                ));
                return InteractionResult.SUCCESS;
            }

            if (state.is(ModBlocks.OMNILINK_RECEIVER)) {
                toggle(level, pos, state);
                if (!level.isClientSide()) player.sendSystemMessage(Component.literal(
                    "§3[OmniLink] §fÉtat du récepteur modifié."
                ));
                return InteractionResult.SUCCESS;
            }

            if (state.is(ModBlocks.OMNIWALL_CONTROLLER)) {
                if (!level.isClientSide()) {
                    int[] c = scan(level, pos, 32);
                    player.sendSystemMessage(Component.literal(
                        "§5[OmniWall] §fScan : " + c[0] + " écran(s), " + c[1]
                        + " récepteur(s), " + c[2] + " routeur(s), " + c[3] + " contrôleur(s)."
                    ));
                    player.sendSystemMessage(Component.literal(
                        c[0] == 0 ? "§7Aucun écran détecté." :
                        "§aÉcrans détectés. Le rendu mural synchronisé reste à implémenter."
                    ));
                }
                return InteractionResult.SUCCESS;
            }

            if (state.is(ModBlocks.OMNILINK_ROUTER)) {
                if (!level.isClientSide()) {
                    int[] c = scan(level, pos, 32);
                    player.sendSystemMessage(Component.literal(
                        "§3[OmniLink Router] §fRéseau local : " + c[0] + " écran(s), "
                        + c[1] + " récepteur(s), " + c[2] + " routeur(s)."
                    ));
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }

    private static boolean isDisplay(BlockState s) {
        return s.is(ModBlocks.OMNI_DISPLAY)
            ;
    }

    private static void toggle(Level level, BlockPos pos, BlockState state) {
        if (!level.isClientSide()) level.setBlock(pos, state.cycle(BlockStateProperties.LIT), 3);
    }

    // screen count, receiver count, router count, controller count
    private static int[] scan(Level level, BlockPos center, int radius) {
        int screens = 0, receivers = 0, routers = 0, controllers = 0;
        MutableBlockPos cursor = new MutableBlockPos();
        for (int x = -radius; x <= radius; x++)
            for (int y = -radius; y <= radius; y++)
                for (int z = -radius; z <= radius; z++) {
                    cursor.set(center.getX() + x, center.getY() + y, center.getZ() + z);
                    BlockState b = level.getBlockState(cursor);
                    if (isDisplay(b)) screens++;
                    else if (b.is(ModBlocks.OMNILINK_RECEIVER)) receivers++;
                    else if (b.is(ModBlocks.OMNILINK_ROUTER)) routers++;
                    else if (b.is(ModBlocks.OMNIWALL_CONTROLLER)) controllers++;
                }
        return new int[]{screens, receivers, routers, controllers};
    }
}
