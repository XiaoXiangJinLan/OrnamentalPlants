package com.jinlan.moreornplants.item.custom;

import com.jinlan.moreornplants.worldgen.dimension.ModDimension;
import com.jinlan.moreornplants.worldgen.dimension.PortalAnchorData;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

public class QunfangScrollBlockItem extends BlockItem {
    public QunfangScrollBlockItem(Block pBlock, Properties pProperties) {
        super(pBlock, pProperties);
    }

    public void appendHoverText(@NotNull ItemStack pStack, @Nullable TooltipContext pContext, List<Component> pTooltipComponents, @NotNull TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.more_orn_plants.qunfang_scroll.tooltip"));
        if (pContext != null) {
            super.appendHoverText(pStack, pContext, pTooltipComponents, pIsAdvanced);
        }
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level,
                                                           @NotNull Player player,
                                                           @NotNull InteractionHand hand) {
        ItemStack scrollStack = player.getItemInHand(hand);
        ItemStack otherStack = player.getItemInHand(
                hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND
        );

        // 条件：一只手是花朵，另一只手是群芳画卷
        boolean hasFlower = otherStack.is(ItemTags.FLOWERS);
        boolean hasScroll = scrollStack.is(this);

        if (!hasFlower || !hasScroll) {
            return InteractionResultHolder.pass(scrollStack);
        }

        if (level.isClientSide()) {
            // 客户端返回成功，让玩家看到挥手/使用动画
            return InteractionResultHolder.success(scrollStack);
        }

        if (player instanceof ServerPlayer serverPlayer) {
            teleport(serverPlayer);
        }

        return InteractionResultHolder.success(scrollStack);
    }

    private void teleport(ServerPlayer player) {
        ServerLevel currentLevel = player.serverLevel();
        boolean inQunfang = currentLevel.dimension().equals(ModDimension.THE_QUNFANG_LEVEL);

        ResourceKey<Level> targetKey = inQunfang
                ? Level.OVERWORLD
                : ModDimension.THE_QUNFANG_LEVEL;

        ServerLevel targetLevel = player.server.getLevel(targetKey);
        if (targetLevel == null) return;

        PortalAnchorData data = PortalAnchorData.get(currentLevel);
        UUID id = player.getUUID();

        Vec3 destination;
        if (inQunfang) {
            data.setQunfangAnchor(id, player.blockPosition());
            BlockPos anchor = data.getOverworldAnchor(id);
            destination = anchor != null
                    ? findSafePosition(player.server.overworld(), anchor, player)
                    : Vec3.atBottomCenterOf(player.server.overworld().getSharedSpawnPos());
        } else {
            data.setOverworldAnchor(id, player.blockPosition());
            BlockPos anchor = data.getQunfangAnchor(id);
            destination = anchor != null
                    ? findSafePosition(targetLevel, anchor, player)
                    : Vec3.atBottomCenterOf(targetLevel.getSharedSpawnPos());
        }

        player.changeDimension(new DimensionTransition(
                targetLevel,
                destination,
                player.getDeltaMovement(),
                player.getYRot(),
                player.getXRot(),
                DimensionTransition.PLAY_PORTAL_SOUND
        ));
    }

    private static Vec3 findSafePosition(ServerLevel level, BlockPos target, ServerPlayer player) {
        if (isSafe(level, target)) return Vec3.atBottomCenterOf(target);
        for (int r = 1; r <= 3; r++) {
            for (int dy = 0; dy <= 3; dy++) {
                for (int dx = -r; dx <= r; dx++) {
                    for (int dz = -r; dz <= r; dz++) {
                        if (Math.abs(dx) != r && Math.abs(dz) != r) continue;
                        BlockPos candidate = target.offset(dx, dy, dz);
                        if (isSafe(level, candidate)) return Vec3.atBottomCenterOf(candidate);
                    }
                }
            }
        }
        return Vec3.atBottomCenterOf(level.getSharedSpawnPos());
    }

    private static boolean isSafe(ServerLevel level, BlockPos pos) {
        if (pos.getY() <= level.getMinBuildHeight() + 1
                || pos.getY() >= level.getMaxBuildHeight() - 1) {
            return false;
        }
        BlockPos below = pos.below();
        var belowState = level.getBlockState(below);
        var atState = level.getBlockState(pos);
        var aboveState = level.getBlockState(pos.above());

        if (atState.getBlock() instanceof com.jinlan.moreornplants.block.QunfangPortalBlock
                || aboveState.getBlock() instanceof com.jinlan.moreornplants.block.QunfangPortalBlock) {
            return false;
        }

        boolean standable = belowState.isFaceSturdy(level, below, net.minecraft.core.Direction.UP);
        boolean bodyFree = atState.getCollisionShape(level, pos).isEmpty();
        boolean headFree = aboveState.getCollisionShape(level, pos.above()).isEmpty();
        boolean noFluid = level.getFluidState(pos).isEmpty()
                && level.getFluidState(pos.above()).isEmpty();

        return standable && bodyFree && headFree && noFluid;
    }
}
