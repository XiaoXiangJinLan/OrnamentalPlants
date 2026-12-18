package com.jinlan.ornplants.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.criterion.ContextAwarePredicate;
import net.minecraft.advancements.criterion.EntityPredicate;
import net.minecraft.advancements.criterion.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class RainyNightTrigger extends SimpleCriterionTrigger<RainyNightTrigger.Instance> {

    @Override
    public Codec<Instance> codec() {
        return Instance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, instance -> instance.matches(player));
    }

    public record Instance(Optional<ContextAwarePredicate> player)
            implements CriterionTriggerInstance, SimpleInstance {

        public static final Codec<Instance> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(Instance::player)
                ).apply(instance, Instance::new)
        );

        public boolean matches(ServerPlayer player) {
            ServerLevel level = player.level();

            boolean isNight = level.isDarkOutside();
            boolean isRainy = level.isRaining();

            return isNight && isRainy;
        }
    }
}