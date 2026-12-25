package com.omnios.block;

import com.omnios.OmniOS;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {

    private ModBlocks() {
    }

    // ==================================================
    // BLOCKS
    // ==================================================

    public static final Block OMNIOS_COMPUTER = register(
            "omni_computer",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(3.5F)
    );

    public static final Block OMNI_DISPLAY = register(
            "omni_display",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(2.0F)
                    .noOcclusion()
    );



    public static final Block OMNILINK_RECEIVER = register(
            "omnilink_receiver",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(2.0F)
    );

    public static final Block OMNIWALL_CONTROLLER = register(
            "omniwall_controller",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(3.0F)
    );

    public static final Block OMNILINK_ROUTER = register(
            "omnilink_router",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(2.5F)
    );

    // ==================================================
    // CREATIVE TAB
    // ==================================================

    public static final ResourceKey<CreativeModeTab> OMNIOS_TAB_KEY =
            ResourceKey.create(
                    Registries.CREATIVE_MODE_TAB,
                    Identifier.fromNamespaceAndPath(
                            OmniOS.MOD_ID,
                            "omnios"
                    )
            );

    public static final CreativeModeTab OMNIOS_TAB =
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.omnios.main"))
                    .icon(() -> new ItemStack(OMNIOS_COMPUTER))
                    .displayItems((parameters, output) -> {
                        output.accept(OMNIOS_COMPUTER);
                        output.accept(OMNI_DISPLAY);
                        output.accept(OMNILINK_RECEIVER);
                        output.accept(OMNIWALL_CONTROLLER);
                        output.accept(OMNILINK_ROUTER);
                    })
                    .build();

    // ==================================================
    // REGISTRATION
    // ==================================================

    private static Block register(
            String name,
            BlockBehaviour.Properties properties
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(
                OmniOS.MOD_ID,
                name
        );

        ResourceKey<Block> blockKey =
                ResourceKey.create(Registries.BLOCK, id);

        Block block = new Block(
                properties.setId(blockKey)
        );

        Registry.register(
                BuiltInRegistries.BLOCK,
                blockKey,
                block
        );

        ResourceKey<Item> itemKey =
                ResourceKey.create(Registries.ITEM, id);

        BlockItem blockItem = new BlockItem(
                block,
                new Item.Properties().setId(itemKey)
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                blockItem
        );

        return block;
    }

    // ==================================================
    // INITIALIZATION
    // ==================================================

    public static void initialize() {

        Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                OMNIOS_TAB_KEY,
                OMNIOS_TAB
        );
    }
}
