package com.jinlan.ornplants.feature.treedecorators;

import com.jinlan.ornplants.init.ModTreeDecoratorTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class FallenLogDecorator extends TreeDecorator {
    public static final MapCodec<FallenLogDecorator> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    BlockStateProvider.CODEC.fieldOf("log_provider").forGetter(d -> d.logProvider),
                    Codec.FLOAT.fieldOf("probability").orElse(0.35f).forGetter(d -> d.probability),
                    BlockStateProvider.CODEC.fieldOf("decorator_provider").forGetter(d -> d.decoratorProvider),
                    Codec.FLOAT.fieldOf("decorator_chance").orElse(0.5f).forGetter(d -> d.decoratorChance)
            ).apply(instance, FallenLogDecorator::new)
    );

    private final BlockStateProvider logProvider;
    private final float probability;
    private final BlockStateProvider decoratorProvider;
    private final float decoratorChance;

    public FallenLogDecorator(BlockStateProvider logProvider, float probability,
                              BlockStateProvider decoratorProvider, float decoratorChance) {
        this.logProvider = logProvider;
        this.probability = probability;
        this.decoratorProvider = decoratorProvider;
        this.decoratorChance = decoratorChance;
    }

    @Override
    protected @NotNull TreeDecoratorType<?> type() {
        return ModTreeDecoratorTypes.FALLEN_LOG_DECORATOR.get();
    }

    private static boolean isPlaceable(WorldGenLevel level, BlockPos pos) {
        return level.isStateAtPosition(pos, BlockState::isAir)
                || level.isStateAtPosition(pos, BlockBehaviour.BlockStateBase::canBeReplaced);
    }

    @Override
    public void place(Context context) {
        if (context.random().nextFloat() >= probability) {
            return;
        }

        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        List<BlockPos> logs = context.logs();
        if (logs.isEmpty()) return;

        int baseGroundY = logs.stream().mapToInt(BlockPos::getY).min().orElse(logs.getFirst().getY());
        BlockPos reference = logs.get(random.nextInt(logs.size()));

        for (int attempt = 0; attempt < 30; attempt++) {
            Direction.Axis axis = random.nextBoolean() ? Direction.Axis.X : Direction.Axis.Z;
            int length = 4 + random.nextInt(3);
            int offset = 2 + random.nextInt(5);
            int dx = axis == Direction.Axis.X ? offset * (random.nextBoolean() ? 1 : -1) : 0;
            int dz = axis == Direction.Axis.Z ? offset * (random.nextBoolean() ? 1 : -1) : 0;
            int yOffset = (2 + random.nextInt(4)) * (random.nextBoolean() ? 1 : -1);
            int groundY = baseGroundY + yOffset;
            BlockPos startPos = new BlockPos(reference.getX() + dx, groundY, reference.getZ() + dz);

            boolean allPlaceable = true;
            List<BlockPos> placedPositions = new ArrayList<>();
            List<Integer> logYLevels = new ArrayList<>();

            for (int i = 0; i < length; i++) {
                BlockPos horizontalPos = startPos.relative(
                        axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH, i);

                int surfaceY = level.getHeight(
                        Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                        horizontalPos.getX(),
                        horizontalPos.getZ());
                BlockPos pos = new BlockPos(horizontalPos.getX(), surfaceY, horizontalPos.getZ());
                logYLevels.add(pos.getY());

                boolean tooClose = logs.stream().anyMatch(log -> {
                    int dx2 = Math.abs(log.getX() - pos.getX());
                    int dz2 = Math.abs(log.getZ() - pos.getZ());
                    return dx2 + dz2 < 2;
                });
                if (tooClose) {
                    allPlaceable = false;
                    break;
                }

                if (!isPlaceable(level, pos)) {
                    allPlaceable = false;
                    break;
                }

                placedPositions.add(pos);
            }

            if (!allPlaceable) continue;

            int minY = Integer.MAX_VALUE;
            int maxY = Integer.MIN_VALUE;
            for (int y : logYLevels) {
                if (y < minY) minY = y;
                if (y > maxY) maxY = y;
            }
            if (maxY - minY > 1) continue;

            if (maxY - minY == 1) {
                int highCount = 0;
                int lowCount = 0;
                for (int y : logYLevels) {
                    if (y == maxY) highCount++;
                    else lowCount++;
                }

                if (highCount == 1) {
                    int highIndex = logYLevels.indexOf(maxY);
                    int neighborIndex = (highIndex == 0) ? 1 : highIndex - 1;
                    if (neighborIndex >= placedPositions.size()) continue;
                    BlockPos orig = placedPositions.get(neighborIndex);
                    BlockPos adjusted = new BlockPos(orig.getX(), maxY, orig.getZ());
                    if (!isPlaceable(level, adjusted)) continue;
                    placedPositions.set(neighborIndex, adjusted);
                    logYLevels.set(neighborIndex, maxY);
                } else if (lowCount == 1) {
                    int lowIndex = logYLevels.indexOf(minY);
                    BlockPos orig = placedPositions.get(lowIndex);
                    BlockPos adjusted = new BlockPos(orig.getX(), maxY, orig.getZ());
                    if (!isPlaceable(level, adjusted)) continue;
                    placedPositions.set(lowIndex, adjusted);
                    logYLevels.set(lowIndex, maxY);
                }
            }

            int supportedCount = 0;
            for (BlockPos pos : placedPositions) {
                BlockPos below = pos.below();
                if (level.isStateAtPosition(below, state ->
                        state.is(BlockTags.SUPPORTS_VEGETATION) || state.is(BlockTags.BASE_STONE_OVERWORLD))) {
                    supportedCount++;
                }
            }

            if (supportedCount >= 4) {
                BlockState logState = logProvider.getState(level, random, placedPositions.getFirst());
                for (BlockPos pos : placedPositions) {
                    BlockState finalState = logState.setValue(RotatedPillarBlock.AXIS, axis);
                    context.setBlock(pos, finalState);
                }
                if (decoratorProvider != null && decoratorChance > 0) {
                    for (BlockPos pos : placedPositions) {
                        if (random.nextFloat() < decoratorChance) {
                            BlockPos above = pos.above();
                            if (level.isStateAtPosition(above, BlockState::isAir)) {
                                BlockState decoratorState = decoratorProvider.getState(level, random, above);
                                context.setBlock(above, decoratorState);
                            }
                        }
                    }
                }
                return;
            }
        }
    }
}
