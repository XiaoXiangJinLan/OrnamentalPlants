package com.jinlan.ornplants.entity;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.entity.custom.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, OrnPlants.MODID);

    private static ResourceKey<EntityType<?>> key(String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(OrnPlants.MODID, name));
    }

    private static DeferredHolder<EntityType<?>, EntityType<ModBoat>> registerBoat(
            String name, ModBoat.Type type) {
        return ENTITY_TYPES.register(name, () -> EntityType.Builder
                .<ModBoat>of((entityType, level) -> new ModBoat(entityType, level, type),
                        MobCategory.MISC)
                .sized(1.375f, 0.5625f)
                .build(key(name)));
    }

    private static DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> registerChestBoat(
            String name, ModBoat.Type type) {
        return ENTITY_TYPES.register(name, () -> EntityType.Builder
                .<ModChestBoat>of((entityType, level) -> new ModChestBoat(entityType, level, type),
                        MobCategory.MISC)
                .sized(1.375f, 0.5625f)
                .build(key(name)));
    }

    // 1. 红梅
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> RED_MEI_BOAT =
            registerBoat("red_mei_boat", ModBoat.Type.RED_MEI);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> RED_MEI_CHEST_BOAT =
            registerChestBoat("red_mei_chest_boat", ModBoat.Type.RED_MEI);

    // 2. 白梅
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> WHITE_MEI_BOAT =
            registerBoat("white_mei_boat", ModBoat.Type.WHITE_MEI);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> WHITE_MEI_CHEST_BOAT =
            registerChestBoat("white_mei_chest_boat", ModBoat.Type.WHITE_MEI);

    // 3. 绿萼梅
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> GREEN_CALYX_MEI_BOAT =
            registerBoat("green_calyx_mei_boat", ModBoat.Type.GREEN_CALYX_MEI);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> GREEN_CALYX_MEI_CHEST_BOAT =
            registerChestBoat("green_calyx_mei_chest_boat", ModBoat.Type.GREEN_CALYX_MEI);

    // 4. 宫粉梅
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> DOUBLE_PINK_MEI_BOAT =
            registerBoat("double_pink_mei_boat", ModBoat.Type.DOUBLE_PINK_MEI);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> DOUBLE_PINK_MEI_CHEST_BOAT =
            registerChestBoat("double_pink_mei_chest_boat", ModBoat.Type.DOUBLE_PINK_MEI);

    // 5. 海棠
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> CRABAPPLE_BOAT =
            registerBoat("crabapple_boat", ModBoat.Type.CRABAPPLE);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> CRABAPPLE_CHEST_BOAT =
            registerChestBoat("crabapple_chest_boat", ModBoat.Type.CRABAPPLE);

    // 6. 杏
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> APRICOT_BOAT =
            registerBoat("apricot_boat", ModBoat.Type.APRICOT);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> APRICOT_CHEST_BOAT =
            registerChestBoat("apricot_chest_boat", ModBoat.Type.APRICOT);

    // 7. 桃
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> PEACH_BOAT =
            registerBoat("peach_boat", ModBoat.Type.PEACH);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> PEACH_CHEST_BOAT =
            registerChestBoat("peach_chest_boat", ModBoat.Type.PEACH);

    // 8. 梨
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> PEAR_BOAT =
            registerBoat("pear_boat", ModBoat.Type.PEAR);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> PEAR_CHEST_BOAT =
            registerChestBoat("pear_chest_boat", ModBoat.Type.PEAR);

    // 9. 紫叶李
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> PURPLE_LEAF_PLUM_BOAT =
            registerBoat("purple_leaf_plum_boat", ModBoat.Type.PURPLE_LEAF_PLUM);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> PURPLE_LEAF_PLUM_CHEST_BOAT =
            registerChestBoat("purple_leaf_plum_chest_boat", ModBoat.Type.PURPLE_LEAF_PLUM);

    // 10. 桂花
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> OSMANTHUS_BOAT =
            registerBoat("osmanthus_boat", ModBoat.Type.OSMANTHUS);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> OSMANTHUS_CHEST_BOAT =
            registerChestBoat("osmanthus_chest_boat", ModBoat.Type.OSMANTHUS);

    // 11. 银杏
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> GINKGO_BOAT =
            registerBoat("ginkgo_boat", ModBoat.Type.GINKGO);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> GINKGO_CHEST_BOAT =
            registerChestBoat("ginkgo_chest_boat", ModBoat.Type.GINKGO);

    // 12. 梧桐
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> CHINESE_PARASOL_BOAT =
            registerBoat("chinese_parasol_boat", ModBoat.Type.CHINESE_PARASOL);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> CHINESE_PARASOL_CHEST_BOAT =
            registerChestBoat("chinese_parasol_chest_boat", ModBoat.Type.CHINESE_PARASOL);

    // 13. 枫香
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> SWEETGUM_BOAT =
            registerBoat("sweetgum_boat", ModBoat.Type.SWEETGUM);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> SWEETGUM_CHEST_BOAT =
            registerChestBoat("sweetgum_chest_boat", ModBoat.Type.SWEETGUM);

    // 14. 樟
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> CAMPHOR_BOAT =
            registerBoat("camphor_boat", ModBoat.Type.CAMPHOR);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> CAMPHOR_CHEST_BOAT =
            registerChestBoat("camphor_chest_boat", ModBoat.Type.CAMPHOR);

    // 15. 珙桐
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> DOVE_TREE_BOAT =
            registerBoat("dove_tree_boat", ModBoat.Type.DOVE_TREE);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> DOVE_TREE_CHEST_BOAT =
            registerChestBoat("dove_tree_chest_boat", ModBoat.Type.DOVE_TREE);

    // 16. 苦楝
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> CHINABERRY_BOAT =
            registerBoat("chinaberry_boat", ModBoat.Type.CHINABERRY);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> CHINABERRY_CHEST_BOAT =
            registerChestBoat("chinaberry_chest_boat", ModBoat.Type.CHINABERRY);

    // 17. 胡杨
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> DESERT_POPLAR_BOAT =
            registerBoat("desert_poplar_boat", ModBoat.Type.DESERT_POPLAR);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> DESERT_POPLAR_CHEST_BOAT =
            registerChestBoat("desert_poplar_chest_boat", ModBoat.Type.DESERT_POPLAR);

    // 18. 紫薇
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoat>> CRAPE_MYRTLE_BOAT =
            registerBoat("crape_myrtle_boat", ModBoat.Type.CRAPE_MYRTLE);
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoat>> CRAPE_MYRTLE_CHEST_BOAT =
            registerChestBoat("crape_myrtle_chest_boat", ModBoat.Type.CRAPE_MYRTLE);

    public static final Supplier<EntityType<ZiyingFox>> ZIYING_FOX =
            ENTITY_TYPES.register("ziying_fox", () -> EntityType.Builder.of(ZiyingFox::new, MobCategory.MONSTER)
                    .sized(0.6F, 0.7F)
                    .eyeHeight(0.4F)
                    .passengerAttachments(new Vec3(0.0, 0.6375, -0.25))
                    .clientTrackingRange(8)
                    .immuneTo(Blocks.SWEET_BERRY_BUSH)
                    .build(key("ziying_fox")));       // ← build(ResourceKey)

    public static final Supplier<EntityType<SuyuFox>> SUYU_FOX =
            ENTITY_TYPES.register("suyu_fox", () -> EntityType.Builder.of(SuyuFox::new, MobCategory.MONSTER)
                    .sized(0.6F, 0.7F)
                    .eyeHeight(0.4F)
                    .passengerAttachments(new Vec3(0.0, 0.6375, -0.25))
                    .clientTrackingRange(8)
                    .immuneTo(Blocks.SWEET_BERRY_BUSH)
                    .build(key("suyu_fox")));

    public static final Supplier<EntityType<BaihuaCat>> BAIHUA_CAT =
            ENTITY_TYPES.register("baihua_cat", () -> EntityType.Builder.of(BaihuaCat::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.7F)
                    .eyeHeight(0.35F)
                    .passengerAttachments(0.5125F)
                    .clientTrackingRange(8)
                    .build(key("baihua_cat")));

    @SubscribeEvent
    public static void onRegisterAttributes(EntityAttributeCreationEvent event) {
        event.put(ZIYING_FOX.get(), ZiyingFox.createAttributes().build());
        event.put(SUYU_FOX.get(), SuyuFox.createAttributes().build());
        event.put(BAIHUA_CAT.get(), BaihuaCat.createAttributes().build());
    }

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}