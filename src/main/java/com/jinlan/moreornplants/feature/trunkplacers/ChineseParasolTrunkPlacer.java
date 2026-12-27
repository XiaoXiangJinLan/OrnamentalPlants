package com.jinlan.moreornplants.feature.trunkplacers;

import com.jinlan.moreornplants.block.ModRotatedPillarBlock;
import com.jinlan.moreornplants.init.ModTrunkPlacerTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class ChineseParasolTrunkPlacer extends TrunkPlacer {
    private static final Direction[] BRANCH_DIRECTIONS = {
            Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST
    };
    public static final MapCodec<ChineseParasolTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.intRange(0, 32).fieldOf("base_height").forGetter(placer -> placer.baseHeight),
                    Codec.intRange(0, 24).fieldOf("height_rand_a").forGetter(placer -> placer.heightRandA),
                    Codec.intRange(0, 24).fieldOf("height_rand_b").forGetter(placer -> placer.heightRandB),
                    Codec.intRange(1, 6).fieldOf("short_branch_length").forGetter(placer -> placer.shortBranchLength),
                    Codec.intRange(1, 8).fieldOf("long_branch_length").forGetter(placer -> placer.longBranchLength)
            ).apply(instance, ChineseParasolTrunkPlacer::new)
    );

    private final int shortBranchLength;
    private final int longBranchLength;

    public ChineseParasolTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, int shortBranchLength, int longBranchLength) {
        super(baseHeight, heightRandA, heightRandB);
        this.shortBranchLength = shortBranchLength;
        this.longBranchLength = longBranchLength;
    }

    @Override
    @NotNull
    protected TrunkPlacerType<?> type() {
        return ModTrunkPlacerTypes.CHINESE_PARASOL_TRUNK_PLACER.get();
    }

    @Override
    @NotNull
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter,
                                                            RandomSource random, int freeTreeHeight, BlockPos pos, TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> foliageAttachments = new ArrayList<>();

        // 每个方向独立分配高度：4 个方向分别从 3 个候选值里取，保证至少 3 个不同高度
        int[] lowerHeights = distributeBranchHeights(freeTreeHeight, random, true);
        int[] upperHeights = distributeBranchHeights(freeTreeHeight, random, false);

        BlockPos currentPos = pos;

        for (int height = 0; height < freeTreeHeight; height++) {
            this.placeLog(level, blockSetter, random, currentPos, config, Direction.Axis.Y);

            for (int i = 0; i < BRANCH_DIRECTIONS.length; i++) {
                Direction direction = BRANCH_DIRECTIONS[i];
                if (height == lowerHeights[i]) {
                    createBranch(level, blockSetter, random, currentPos, direction, config,
                            foliageAttachments, this.longBranchLength, 0.3f);
                }
                if (height == upperHeights[i]) {
                    createBranch(level, blockSetter, random, currentPos, direction, config,
                            foliageAttachments, this.shortBranchLength, 0.2f);
                }
            }

            currentPos = currentPos.above();
        }

        foliageAttachments.add(new FoliagePlacer.FoliageAttachment(currentPos.below(), 0, false));
        return foliageAttachments;
    }

    private int[] distributeBranchHeights(int freeTreeHeight, RandomSource random, boolean isLower) {
        int baseOffset = isLower ? 7 : 3;

        // 3 个候选高度（与原实现同样的 offset 范围）
        int[] pool = new int[3];
        for (int i = 0; i < 3; i++) {
            pool[i] = Math.max(1, freeTreeHeight - (baseOffset + i));
        }

        // 打乱候选池
        for (int i = pool.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = pool[i];
            pool[i] = pool[j];
            pool[j] = tmp;
        }

        // 前 3 个方向各拿一个不同高度，第 4 个方向随机重复
        int[] heights = {pool[0], pool[1], pool[2], pool[random.nextInt(3)]};

        // 再打乱方向顺序，避免"重复的那个永远是最后一个方向"
        for (int i = heights.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = heights[i];
            heights[i] = heights[j];
            heights[j] = tmp;
        }

        return heights;
    }

    private void createBranch(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter,
                              RandomSource random, BlockPos startPos, Direction direction,
                              TreeConfiguration config, List<FoliagePlacer.FoliageAttachment> foliageAttachments,
                              int branchLength, float upwardChance) {
        BlockPos currentPos = startPos;
        Direction.Axis horizontalAxis = getAxisFromDirection(direction);

        for (int i = 0; i < branchLength; i++) {
            currentPos = currentPos.relative(direction);

            // 偶尔向上拐，否则保持水平
            if (i > 0 && random.nextFloat() < upwardChance) {
                currentPos = currentPos.above();
                this.placeLog(level, blockSetter, random, currentPos, config, Direction.Axis.Y);
            } else {
                this.placeLog(level, blockSetter, random, currentPos, config, horizontalAxis);
            }

            if (i == branchLength - 1) {
                foliageAttachments.add(new FoliagePlacer.FoliageAttachment(currentPos, 0, false));
            }
        }
    }

    // 根据方向获取原木轴
    private Direction.Axis getAxisFromDirection(Direction direction) {
        return switch (direction) {
            case NORTH, SOUTH -> Direction.Axis.Z;
            case EAST, WEST -> Direction.Axis.X;
            default -> Direction.Axis.Y;
        };
    }

    // 重写placeLog方法以支持方向
    protected void placeLog(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter,
                            RandomSource random, BlockPos pos, TreeConfiguration config, Direction.Axis axis) {
        BlockState logState = config.trunkProvider.getState(random, pos)
                .setValue(ModRotatedPillarBlock.AXIS, axis);
        blockSetter.accept(pos, logState);
    }
}
