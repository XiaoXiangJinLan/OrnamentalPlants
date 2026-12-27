package com.jinlan.moreornplants.block;

import com.jinlan.moreornplants.init.ModParticleTypes;
import com.jinlan.moreornplants.util.ModTags;
import com.jinlan.moreornplants.util.QunfangTeleportHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jetbrains.annotations.NotNull;

public class QunfangPortalBlock extends HorizontalDirectionalBlock {
    public QunfangPortalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public void entityInside(@NotNull BlockState state, @NotNull Level level,
                             @NotNull BlockPos pos, @NotNull Entity entity) {
        if (level.isClientSide) return;
        if (!entity.canChangeDimensions()) return;
        if (entity.isOnPortalCooldown()) return;

        if (entity instanceof Player player) {
            boolean hasFlower = player.getMainHandItem().is(ItemTags.FLOWERS)
                    || player.getOffhandItem().is(ItemTags.FLOWERS);
            if (!hasFlower) return;
        } else {
            if (!entity.getType().is(ModTags.EntityTypes.QUNFANG_ALLOWED)) return;
        }

        QunfangTeleportHelper.teleport(entity, (ServerLevel) level); // 委托给 Helper
    }

    @Override
    public void animateTick(@NotNull BlockState state, @NotNull Level level,
                            @NotNull BlockPos pos, @NotNull RandomSource random) {
        if (random.nextInt(50) == 0) {
            level.playLocalSound(
                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS,
                    0.5F, random.nextFloat() * 0.4F + 0.8F, false);
        }

        Direction back = state.getValue(FACING).getOpposite();

        double xMin = pos.getX();
        double xMax = pos.getX() + 1.0;
        double zMin = pos.getZ();
        double zMax = pos.getZ() + 1.0;

        if (back.getStepX() > 0) {
            xMin = pos.getX() + 0.5;
        } else if (back.getStepX() < 0) {
            xMax = pos.getX() + 0.5;
        } else if (back.getStepZ() > 0) {
            zMin = pos.getZ() + 0.5;
        } else if (back.getStepZ() < 0) {
            zMax = pos.getZ() + 0.5;
        }

        for (int i = 0; i < 1; i++) {
            double x = xMin + random.nextDouble() * (xMax - xMin);
            double y = pos.getY() + random.nextDouble();
            double z = zMin + random.nextDouble() * (zMax - zMin);

            double vx = (random.nextFloat() - 0.5) * 0.5;
            double vy = (random.nextFloat() - 0.5) * 0.5;
            double vz = (random.nextFloat() - 0.5) * 0.5;

            level.addParticle(ModParticleTypes.BAIHUA_CAT.get(), x, y, z, vx, vy, vz);
        }
    }
}
