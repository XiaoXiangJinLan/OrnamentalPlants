package com.jinlan.ornplants.event;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.OrnPlantsClient;
import com.jinlan.ornplants.block.ModBlockEntities;
import com.jinlan.ornplants.init.ModParticleTypes;
import com.jinlan.ornplants.item.ModItems;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.blockentity.ShelfRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@Mod(value = OrnPlants.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = OrnPlants.MODID, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.RED_MEI_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.RED_MEI_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.WHITE_MEI_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.WHITE_MEI_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.GREEN_CALYX_MEI_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.GREEN_CALYX_MEI_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.DOUBLE_PINK_MEI_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.DOUBLE_PINK_MEI_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CRABAPPLE_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CRABAPPLE_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.APRICOT_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.APRICOT_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.PEACH_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.PEACH_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.PEAR_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.PEAR_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.PURPLE_LEAF_PLUM_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.PURPLE_LEAF_PLUM_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.OSMANTHUS_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.OSMANTHUS_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.GINKGO_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.GINKGO_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.SWEETGUM_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.SWEETGUM_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CHINESE_PARASOL_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CHINESE_PARASOL_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CAMPHOR_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CAMPHOR_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.DOVE_TREE_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.DOVE_TREE_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CHINABERRY_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CHINABERRY_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.DESERT_POPLAR_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.DESERT_POPLAR_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CRAPE_MYRTLE_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(OrnPlantsClient.ModModelLayers.CRAPE_MYRTLE_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_SIGN.get(), StandingSignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_HANGING_SIGN.get(), HangingSignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_SHELF.get(), ShelfRenderer::new);
    }

    private static void spawnSwordParticle(Player player, SimpleParticleType particleType, int count) {
        var level = player.level();
        var lookVec = player.getLookAngle();
        double startX = player.getX();
        double startY = player.getY() + player.getEyeHeight() - 0.2;
        double startZ = player.getZ();

        double rightX = lookVec.z;
        double rightZ = -lookVec.x;
        double upX = 0;
        double upY = 1;
        double upZ = 0;

        for (int i = 0; i < count; i++) {
            double distance = 1.2 + level.getRandom().nextDouble() * 0.8;
            double lateral = (level.getRandom().nextDouble() - 0.5) * 3.2;
            double vertical = (level.getRandom().nextDouble() - 0.5);

            double x = startX + lookVec.x * distance + rightX * lateral + upX * vertical;
            double z = startZ + lookVec.z * distance + rightZ * lateral + upZ * vertical;
            double y = startY + lookVec.y * distance + upY * vertical;

            double vx = (level.getRandom().nextDouble() - 0.5) * 0.2;
            double vz = (level.getRandom().nextDouble() - 0.5) * 0.2;
            double vy = level.getRandom().nextDouble() * 0.2;

            level.addParticle(particleType, x, y, z, vx, vy, vz);
        }
    }

    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        if (!event.getEntity().level().isClientSide()) return;
        Player player = event.getEntity();
        ItemStack weapon = player.getMainHandItem();
        if (weapon.is(ModTags.Items.ZIYING_TOOLS)) {
            spawnSwordParticle(player, ModParticleTypes.ZIYING_FOX.get(), 20);
        } else if (weapon.is(ModTags.Items.SUYU_TOOLS)) {
            spawnSwordParticle(player, ModParticleTypes.SUYU_FOX.get(), 20);
        } else if (weapon.is(ModTags.Items.ZIYU_YUANYANG_TOOLS)) {
            spawnSwordParticle(player, ModParticleTypes.ZIYU_YUANYANG.get(), 24);
        } else if (weapon.is(ModItems.PEACH_WOODEN_SWORD.get())) {
            spawnSwordParticle(player, ModParticleTypes.IMMORTAL_PEACH_LEAVES.get(), 16);
        } else if (weapon.is(ModItems.CAMPHOR_WOODEN_SWORD.get())) {
            spawnSwordParticle(player, ModParticleTypes.CAMPHOR_LEAVES.get(), 16);
        } else if (weapon.is(ModItems.CHINESE_PARASOL_WOODEN_SWORD.get())) {
            spawnSwordParticle(player, ModParticleTypes.YELLOW_CHINESE_PARASOL_LEAVES.get(), 12);
        } else if (weapon.is(ModItems.BAIHUA_SWORD.get()) || weapon.is(ModItems.QUNFANG_SCROLL.get())) {
            spawnSwordParticle(player, ModParticleTypes.BAIHUA_CAT.get(), 24);
        }
    }

    @SubscribeEvent
    public static void onLeftClickEmpty(PlayerInteractEvent.LeftClickEmpty event) {
        if (!event.getEntity().level().isClientSide()) return;
        Player player = event.getEntity();
        ItemStack weapon = player.getMainHandItem();
        if (weapon.is(ModTags.Items.ZIYING_TOOLS)) {
            spawnSwordParticle(player, ModParticleTypes.ZIYING_FOX.get(), 20);
        } else if (weapon.is(ModTags.Items.SUYU_TOOLS)) {
            spawnSwordParticle(player, ModParticleTypes.SUYU_FOX.get(), 20);
        } else if (weapon.is(ModTags.Items.ZIYU_YUANYANG_TOOLS)) {
            spawnSwordParticle(player, ModParticleTypes.ZIYU_YUANYANG.get(), 24);
        } else if (weapon.is(ModItems.PEACH_WOODEN_SWORD.get())) {
            spawnSwordParticle(player, ModParticleTypes.IMMORTAL_PEACH_LEAVES.get(), 16);
        } else if (weapon.is(ModItems.CAMPHOR_WOODEN_SWORD.get())) {
            spawnSwordParticle(player, ModParticleTypes.CAMPHOR_LEAVES.get(), 16);
        } else if (weapon.is(ModItems.CHINESE_PARASOL_WOODEN_SWORD.get())) {
            spawnSwordParticle(player, ModParticleTypes.YELLOW_CHINESE_PARASOL_LEAVES.get(), 12);
        } else if (weapon.is(ModItems.BAIHUA_SWORD.get()) || weapon.is(ModItems.QUNFANG_SCROLL.get())) {
            spawnSwordParticle(player, ModParticleTypes.BAIHUA_CAT.get(), 24);
        }
    }

    private static void spawnSwordParticle2(Player player, SimpleParticleType particleType) {
        var level = player.level();

        double yawRad = Math.toRadians(player.yBodyRot);
        double sideZ = Math.sin(yawRad);
        double forwardZ = Math.cos(yawRad);

        double forwardX = -sideZ;

        double backOffset = 0.2;
        double baseX = player.getX() - forwardX * backOffset;
        double baseZ = player.getZ() - forwardZ * backOffset;
        double upOffset = 0.2;
        double baseY = player.getY() + player.getBbHeight() / 2 + upOffset;

        for (int i = 0; i < 1; i++) {
            double sideRadius = 1.8;
            double forwardRadius = 0.9;
            double verticalRadius = 1.2;

            double sideOffset    = (level.getRandom().nextDouble() - 0.5) * sideRadius;
            double forwardOffset = (level.getRandom().nextDouble() - 0.5) * forwardRadius;

            double x = baseX + forwardZ * sideOffset + forwardX * forwardOffset;
            double y = baseY + (level.getRandom().nextDouble() - 0.5) * verticalRadius;
            double z = baseZ + sideZ * sideOffset + forwardZ * forwardOffset;

            double vx = (level.getRandom().nextDouble() - 0.5) * 0.6;
            double vz = (level.getRandom().nextDouble() - 0.5) * 0.6;
            double vy = level.getRandom().nextDouble() * 0.2 + 0.1;

            level.addParticle(particleType, x, y, z, vx, vy, vz);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide()) return;
        ItemStack weapon = player.getMainHandItem();
        ItemStack offHand = player.getOffhandItem();
        if (player.tickCount % 4 == 0) {
            if (weapon.is(ModItems.BAIHUA_SWORD) || weapon.is(ModItems.QUNFANG_SCROLL)) {
                spawnSwordParticle2(player, ModParticleTypes.BAIHUA_CAT.get());
            }
            if (offHand.is(ModItems.BAIHUA_SWORD) || offHand.is(ModItems.QUNFANG_SCROLL)) {
                spawnSwordParticle2(player, ModParticleTypes.BAIHUA_CAT.get());
            }
        }
        if (player.tickCount % 6 == 0) {
            if (weapon.is(ModTags.Items.ZIYING_TOOLS) || weapon.is(ModItems.ZIYING_BEAD)) {
                spawnSwordParticle2(player, ModParticleTypes.ZIYING_FOX.get());
            } else if (weapon.is(ModTags.Items.SUYU_TOOLS) || weapon.is(ModItems.SUYU_BEAD)) {
                spawnSwordParticle2(player, ModParticleTypes.SUYU_FOX.get());
            } else if (weapon.is(ModTags.Items.ZIYU_YUANYANG_TOOLS) || weapon.is(ModItems.ZIYU_YUANYANG_BEAD)) {
                spawnSwordParticle2(player, ModParticleTypes.ZIYU_YUANYANG.get());
            } else if (weapon.is(ModItems.PEACH_WOODEN_SWORD)) {
                spawnSwordParticle2(player, ModParticleTypes.IMMORTAL_PEACH_LEAVES.get());
            }
            if (offHand.is(ModTags.Items.ZIYING_TOOLS) || offHand.is(ModItems.ZIYING_BEAD)) {
                spawnSwordParticle2(player, ModParticleTypes.ZIYING_FOX.get());
            } else if (offHand.is(ModTags.Items.SUYU_TOOLS) || offHand.is(ModItems.SUYU_BEAD)) {
                spawnSwordParticle2(player, ModParticleTypes.SUYU_FOX.get());
            } else if (offHand.is(ModTags.Items.ZIYU_YUANYANG_TOOLS) || offHand.is(ModItems.ZIYU_YUANYANG_BEAD)) {
                spawnSwordParticle2(player, ModParticleTypes.ZIYU_YUANYANG.get());
            } else if (offHand.is(ModItems.PEACH_WOODEN_SWORD)) {
                spawnSwordParticle2(player, ModParticleTypes.IMMORTAL_PEACH_LEAVES.get());
            }
        }
        if (player.tickCount % 8 == 0) {
            if (weapon.is(ModItems.CAMPHOR_WOODEN_SWORD)) {
                spawnSwordParticle2(player, ModParticleTypes.CAMPHOR_LEAVES.get());
            } else if (weapon.is(ModItems.CHINESE_PARASOL_WOODEN_SWORD)) {
                spawnSwordParticle2(player, ModParticleTypes.YELLOW_CHINESE_PARASOL_LEAVES.get());
            }
            if (offHand.is(ModItems.CAMPHOR_WOODEN_SWORD)) {
                spawnSwordParticle2(player, ModParticleTypes.CAMPHOR_LEAVES.get());
            } else if (offHand.is(ModItems.CHINESE_PARASOL_WOODEN_SWORD)) {
                spawnSwordParticle2(player, ModParticleTypes.YELLOW_CHINESE_PARASOL_LEAVES.get());
            }
        }
    }
}
