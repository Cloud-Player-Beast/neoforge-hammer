package com.compat.neoforgehammer.hammer;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * NeoForge Hammer 方块（MI forge hammer 的 GUI 版本）。
 * 独立移植/适配自 StaTech Companion Mod (stcm) 1.0.7（StaTech Industry 2 配套模组，原作者 TheStaticVoid）。
 */
public class NeoForgeHammerBlock extends BaseEntityBlock {

    public static final MapCodec<NeoForgeHammerBlock> CODEC = simpleCodec(NeoForgeHammerBlock::new);

    private final VoxelShape shape;

    public NeoForgeHammerBlock(BlockBehaviour.Properties properties) {
        super(properties);
        int[] partHeight = {4, 1, 5, 5};
        int[] partWidth = {14, 10, 8, 14};
        VoxelShape[] parts = new VoxelShape[partHeight.length];
        float currentY = 0.0F;
        for (int i = 0; i < partHeight.length; i++) {
            float o = (16.0F - partWidth[i]) / 32.0F;
            float e = o + partWidth[i] / 16.0F;
            parts[i] = Shapes.box(o, currentY, o, e, currentY + partHeight[i] / 16.0F, e);
            currentY += partHeight[i] / 16.0F;
        }
        VoxelShape combined = parts[0];
        for (int i = 1; i < parts.length; i++) {
            combined = Shapes.or(combined, parts[i]);
        }
        this.shape = combined;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new NeoForgeHammerBlockEntity(pos, state);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.shape;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        openContainer(level, pos, player);
        return InteractionResult.CONSUME;
    }

    public void openContainer(Level level, BlockPos pos, Player player) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof NeoForgeHammerBlockEntity hammer) {
            player.openMenu(hammer);
        }
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof NeoForgeHammerBlockEntity && level instanceof ServerLevel) {
                Containers.dropContents(level, pos, (NeoForgeHammerBlockEntity) blockEntity);
            }
            super.onRemove(state, level, pos, newState, isMoving);
        }
    }
}
