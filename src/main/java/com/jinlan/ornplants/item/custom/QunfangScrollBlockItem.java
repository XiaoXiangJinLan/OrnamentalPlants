package com.jinlan.ornplants.item.custom;

import com.jinlan.ornplants.block.QunfangPortalBlock;
import com.jinlan.ornplants.worldgen.dimension.ModDimension;
import com.jinlan.ornplants.worldgen.dimension.PortalAnchorData;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;
import java.util.function.Consumer;

public class QunfangScrollBlockItem extends BlockItem {
    public QunfangScrollBlockItem(Block pBlock, Properties pProperties) {
        super(pBlock, pProperties.useBlockDescriptionPrefix());
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.ornamental_plants.qunfang_scroll.tooltip"));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        // 仅在服务端执行传送逻辑
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        // 1. 获取另一只手
        InteractionHand otherHand = (hand == InteractionHand.MAIN_HAND)
                ? InteractionHand.OFF_HAND
                : InteractionHand.MAIN_HAND;
        ItemStack otherStack = player.getItemInHand(otherHand);

        // 2. 检查另一只手是否持有花朵
        if (!otherStack.is(ItemTags.FLOWERS)) {
            return InteractionResult.FAIL;
        }

        // 3. 执行传送
        ServerPlayer serverPlayer = (ServerPlayer) player;
        ServerLevel serverLevel = (ServerLevel) level;

        // 构造传送目标
        TeleportTransition transition = createPortalTransition(serverLevel, serverPlayer);
        if (transition != null) {
            serverPlayer.teleport(transition);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.FAIL;
    }

    //构造传送信息。这里复用了 QunfangPortalBlock 中的维度判断和锚点逻辑。
    private TeleportTransition createPortalTransition(ServerLevel level, ServerPlayer player) {
        boolean isInQunfang = level.dimension().equals(ModDimension.THE_QUNFANG_LEVEL);
        ResourceKey<Level> targetKey = isInQunfang ? Level.OVERWORLD : ModDimension.THE_QUNFANG_LEVEL;

        ServerLevel targetLevel = level.getServer().getLevel(targetKey);
        if (targetLevel == null) return null;

        PortalAnchorData data = PortalAnchorData.get(level);
        UUID id = player.getUUID();

        // 复现 QunfangPortalBlock.getPortalDestination 中的锚点逻辑
        BlockPos anchor;
        if (isInQunfang) {
            data.setQunfangAnchor(id, player.blockPosition());
            anchor = data.getOverworldAnchor(id);
        } else {
            data.setOverworldAnchor(id, player.blockPosition());
            anchor = data.getQunfangAnchor(id);
        }

        // 如果没有历史锚点，则回退到目标维度的世界出生点
        if (anchor == null) {
            anchor = targetLevel.getLevelData().getRespawnData().pos();
        }

        // 注意：QunfangPortalBlock 中的 findSafePosition 是 private static 方法，
        // 你需要将其改为 public static，或者在物品类中复制一份简化版本。
        // 这里假设你已将 findSafePosition 改为 public static。
        Vec3 destination = QunfangPortalBlock.findSafePosition(targetLevel, anchor);

        return new TeleportTransition(
                targetLevel,
                destination,
                player.getDeltaMovement(),
                player.getYRot(),
                player.getXRot(),
                Relative.union(Relative.DELTA, Relative.ROTATION),
                TeleportTransition.PLAY_PORTAL_SOUND
        );
    }
}
