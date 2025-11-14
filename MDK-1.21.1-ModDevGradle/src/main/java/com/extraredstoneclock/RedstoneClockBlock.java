package com.extraredstoneclock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class RedstoneClockBlock extends Block {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");

    public RedstoneClockBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide) {
            level.scheduleTick(pos, this, 2); // Schedule first tick after 0.1 seconds
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean powered = state.getValue(POWERED);

        if (powered) {
            // Turn off after 1 tick
            level.setBlock(pos, state.setValue(POWERED, false), 3);
            level.scheduleTick(pos, this, 1); // Schedule next pulse (1 tick to make total cycle 2 ticks)
        } else {
            // Turn on for 1 tick
            level.setBlock(pos, state.setValue(POWERED, true), 3);
            level.scheduleTick(pos, this, 1); // Schedule turn off after 1 tick
        }

        // Update neighbors
        level.updateNeighborsAt(pos, this);
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) ? 15 : 0;
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }
}
