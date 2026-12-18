package com.jinlan.ornplants.item.custom;

import com.jinlan.ornplants.util.ModTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;

public final class ModToolMaterial {
    public static final ToolMaterial PEACH =
            new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 2.0F, 0.0F, 15, ModTags.Items.PEACH_LOGS);
    public static final ToolMaterial CAMPHOR =
            new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 2.0F, 0.0F, 15, ModTags.Items.CAMPHOR_LOGS);
    public static final ToolMaterial CHINESE_PARASOL =
            new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 2.0F, 0.0F, 15, ModTags.Items.CHINESE_PARASOL_LOGS);
    public static final ToolMaterial ZIYING =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1695, 7.0F, 2.0F, 12, ModTags.Items.ZIYING_TOOL_MATERIALS);
    public static final ToolMaterial SUYU =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1695, 6.0F, 2.0F, 14, ModTags.Items.SUYU_TOOL_MATERIALS);
    public static final ToolMaterial ZIYU_YUANYANG =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1695, 6.5F, 3.0F, 13, ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS);
    public static final ToolMaterial ZHUIYUE =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 9999, 0.0F, 3.0F, 15, ModTags.Items.ZHUIYUE_TOOL_MATERIALS);
    public static final ToolMaterial CAIYUN =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 6666, 0.0F, 3.0F, 15, ModTags.Items.CAIYUN_TOOL_MATERIALS);
    public static final ToolMaterial BAIHUA =
            new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 200, 3.0F, 1.0F, 15, ItemTags.FLOWERS);

    private ModToolMaterial() {}
}