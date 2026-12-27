package com.jinlan.moreornplants.item.custom;

import com.jinlan.moreornplants.util.QunfangTeleportHelper;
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
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

public class QunfangScrollBlockItem extends BlockItem {
    public QunfangScrollBlockItem(Block pBlock, Properties pProperties) {
        super(pBlock, pProperties);
    }

    public void appendHoverText(@NotNull ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, @NotNull TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.more_orn_plants.qunfang_scroll.tooltip"));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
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
        QunfangTeleportHelper.teleport(player, (ServerLevel) player.level());
    }
}
