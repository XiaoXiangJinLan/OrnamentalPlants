package com.jinlan.ornplants.worldgen.dimension;

import com.jinlan.ornplants.OrnPlants;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PortalAnchorData extends SavedData {
    private static final Codec<Map<UUID, BlockPos>> ANCHOR_MAP_CODEC =
            Codec.unboundedMap(
                    Codec.STRING.xmap(UUID::fromString, UUID::toString),
                    BlockPos.CODEC
            );

    public static final Codec<PortalAnchorData> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ANCHOR_MAP_CODEC.fieldOf("QunfangAnchors").orElse(Map.of())
                            .forGetter(d -> d.qunfangAnchors),
                    ANCHOR_MAP_CODEC.fieldOf("OverworldAnchors").orElse(Map.of())
                            .forGetter(d -> d.overworldAnchors)
            ).apply(instance, PortalAnchorData::new)
    );

    public static final SavedDataType<PortalAnchorData> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "portal_anchors"),
            PortalAnchorData::new,
            CODEC
    );

    public PortalAnchorData() {
    }

    public static PortalAnchorData get(ServerLevel anyLevel) {
        ServerLevel overworld = anyLevel.getServer().overworld();
        return overworld.getDataStorage().computeIfAbsent(TYPE);
    }

    private final Map<UUID, BlockPos> qunfangAnchors   = new HashMap<>();
    private final Map<UUID, BlockPos> overworldAnchors = new HashMap<>();

    private PortalAnchorData(Map<UUID, BlockPos> qunfang, Map<UUID, BlockPos> overworld) {
        this.qunfangAnchors.putAll(qunfang);
        this.overworldAnchors.putAll(overworld);
    }

    // ---------- 读写锚点 ----------
    public BlockPos getQunfangAnchor(UUID id)   { return qunfangAnchors.get(id); }
    public BlockPos getOverworldAnchor(UUID id) { return overworldAnchors.get(id); }

    public void setQunfangAnchor(UUID id, BlockPos pos) {
        qunfangAnchors.put(id, pos);
        setDirty();
    }

    public void setOverworldAnchor(UUID id, BlockPos pos) {
        overworldAnchors.put(id, pos);
        setDirty();
    }
}