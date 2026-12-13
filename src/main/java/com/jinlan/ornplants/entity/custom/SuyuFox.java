package com.jinlan.ornplants.entity.custom;

import com.jinlan.ornplants.entity.ModEntities;
import com.jinlan.ornplants.init.ModParticleTypes;
import com.jinlan.ornplants.item.ModItems;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Predicate;

public class SuyuFox extends ZiyingFox {
    public SuyuFox(EntityType<? extends ZiyingFox> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createAnimalAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.33F)
                .add(Attributes.MAX_HEALTH, 36.0)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.ATTACK_DAMAGE, 9.0)
                .add(Attributes.SAFE_FALL_DISTANCE, 5.0);
    }

    @Override
    public SuyuFox getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        SuyuFox suyuFox = ModEntities.SUYU_FOX.get().create(level, EntitySpawnReason.BREEDING);
        if (suyuFox != null && otherParent instanceof SuyuFox) {
            if (this.isTame()) {
                suyuFox.setOwnerReference(this.getOwnerReference());
                suyuFox.setTame(true, true);
            }
        }
        return suyuFox;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ModTags.Items.SUYU_FOX_FOOD);
    }

    @Override
    public boolean isBeadFood(ItemStack stack) {
        return stack.is(ModTags.Items.SUYU_FOX_APPEAL_TO);
    }

    @Override
    protected SimpleParticleType getParticle() {
        return ModParticleTypes.SUYU_FOX.get();
    }

    @Override
    protected Item getBeadItem() {
        return ModItems.SUYU_BEAD.get();
    }

    @Override
    protected MobEffectInstance getEffect() {
        return new MobEffectInstance(MobEffects.REGENERATION, 120, 0);
    }

    @Override
    public Predicate<ItemStack> getTemptItem() {
        return stack -> stack.is(ModTags.Items.SUYU_FOX_APPEAL_TO);
    }

    @Override
    protected void onHurt() {
        this.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 240, 0));
        this.playSound(SoundEvents.FOX_SCREECH, 1.0F, 1.0F);
    }
}
