package com.omnios.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/** Shared active/inactive state for OmniOS hardware blocks. */
public class OmniBlock extends Block {
    public OmniBlock(BlockBehaviour.Properties properties) {
        super(properties.lightLevel(state ->
            state.getValue(BlockStateProperties.LIT) ? 9 : 0
        ));
        this.registerDefaultState(this.stateDefinition.any()
            .setValue(BlockStateProperties.LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.LIT);
    }
}
