package com.jinlan.ornplants.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.criterion.ContextAwarePredicate;
import net.minecraft.advancements.criterion.EntityPredicate;
import net.minecraft.advancements.criterion.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.MoonPhase;

import java.util.Optional;

public class MoonlightTrigger extends SimpleCriterionTrigger<MoonlightTrigger.Instance> {
    @Override
    public Codec<Instance> codec() {
        return Instance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, instance -> instance.matches(player));
    }

    public record Instance(Optional<ContextAwarePredicate> player) implements CriterionTriggerInstance, SimpleInstance {

        public static final Codec<Instance> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(Instance::player)
                ).apply(instance, Instance::new)
        );

        public boolean matches(ServerPlayer player) {
            ServerLevel level = player.level();

            boolean isNight = level.isDarkOutside();
            MoonPhase moonPhase = level.environmentAttributes().getValue(EnvironmentAttributes.MOON_PHASE, player.blockPosition());
            boolean isFullMoon = moonPhase == MoonPhase.FULL_MOON;
            boolean isClear = !level.isRaining() && !level.isThundering();

            return isNight && isFullMoon && isClear;
        }
    }
}
