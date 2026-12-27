package com.jinlan.moreornplants.util;

import com.jinlan.moreornplants.block.QunfangPortalBlock;
import com.jinlan.moreornplants.worldgen.dimension.ModDimension;
import com.jinlan.moreornplants.worldgen.dimension.PortalAnchorData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.util.ITeleporter;

import java.util.UUID;
import java.util.function.Function;

public final class QunfangTeleportHelper {

    private QunfangTeleportHelper() {}

    public static void teleport(Entity entity, ServerLevel level) {
        boolean isInQunfang = level.dimension().equals(ModDimension.THE_QUNFANG_LEVEL);
        ResourceKey<Level> targetKey = isInQunfang ? Level.OVERWORLD : ModDimension.THE_QUNFANG_LEVEL;

        ServerLevel targetLevel = level.getServer().getLevel(targetKey);
        if (targetLevel == null) return;

        PortalAnchorData data = PortalAnchorData.get(level);
        UUID id = entity.getUUID();

        BlockPos destination;
        if (isInQunfang) {
            data.setQunfangAnchor(id, entity.blockPosition());
            BlockPos anchor = data.getOverworldAnchor(id);
            ServerLevel overworld = level.getServer().overworld();
            destination = anchor != null ? findSafePosition(overworld, anchor) : overworld.getSharedSpawnPos();
        } else {
            data.setOverworldAnchor(id, entity.blockPosition());
            BlockPos anchor = data.getQunfangAnchor(id);
            destination = anchor != null ? findSafePosition(targetLevel, anchor) : targetLevel.getSharedSpawnPos();
        }

        entity.setPortalCooldown(80);

        level.playSound(null, entity.getX(), entity.getY(), entity.getZ(),
                SoundEvents.PORTAL_TRAVEL, SoundSource.BLOCKS, 0.5F, 1.0F);

        entity.changeDimension(targetLevel, new QunfangTeleporter(destination));

        if (entity instanceof ServerPlayer player) {
            player.connection.teleport(
                    destination.getX() + 0.5,
                    destination.getY(),
                    destination.getZ() + 0.5,
                    player.getYRot(),
                    player.getXRot()
            );
        }
    }

    private static final class QunfangTeleporter implements ITeleporter {
        private final BlockPos destination;

        QunfangTeleporter(BlockPos destination) {
            this.destination = destination;
        }

        @Override
        public Entity placeEntity(Entity entity, ServerLevel currentWorld, ServerLevel destWorld,
                                  float yaw, Function<Boolean, Entity> repositionEntity) {
            Entity newEntity = repositionEntity.apply(false);
            newEntity.moveTo(
                    destination.getX() + 0.5,
                    destination.getY(),
                    destination.getZ() + 0.5,
                    newEntity.getYRot(),
                    newEntity.getXRot()
            );
            return newEntity;
        }
    }

    private static BlockPos findSafePosition(ServerLevel level, BlockPos target) {
        if (isSafe(level, target)) return target;

        for (int r = 1; r <= 3; r++) {
            for (int dy = 0; dy <= 3; dy++) {
                for (int dx = -r; dx <= r; dx++) {
                    for (int dz = -r; dz <= r; dz++) {
                        if (Math.abs(dx) != r && Math.abs(dz) != r) continue;
                        BlockPos candidate = target.offset(dx, dy, dz);
                        if (isSafe(level, candidate)) return candidate;
                    }
                }
            }
        }
        return level.getSharedSpawnPos();
    }

    private static boolean isSafe(ServerLevel level, BlockPos pos) {
        if (pos.getY() <= level.getMinBuildHeight() + 1
                || pos.getY() >= level.getMaxBuildHeight() - 1) {
            return false;
        }
        BlockPos below = pos.below();
        BlockState belowState = level.getBlockState(below);
        BlockState atState = level.getBlockState(pos);
        BlockState aboveState = level.getBlockState(pos.above());
        if (atState.getBlock() instanceof QunfangPortalBlock
                || aboveState.getBlock() instanceof QunfangPortalBlock) {
            return false;
        }

        boolean standable = belowState.isFaceSturdy(level, below, Direction.UP);
        boolean bodyFree = atState.getCollisionShape(level, pos).isEmpty();
        boolean headFree = aboveState.getCollisionShape(level, pos.above()).isEmpty();
        boolean noFluid = level.getFluidState(pos).isEmpty()
                && level.getFluidState(pos.above()).isEmpty();

        return standable && bodyFree && headFree && noFluid;
    }
}