package com.konkentrate.neogeo;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.Pack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@EventBusSubscriber(modid = NeoGeo.MODID)
public class NeoGeoFeaturePacks {

    @SubscribeEvent
    public static void addFeaturePacks(final AddPackFindersEvent event) {
        if (event.getPackType() != PackType.SERVER_DATA) {
            return;
        }

        if (Config.WORLDGEN_PRESET.get() != Config.WorldgenPreset.VANILLA) {
            event.addPackFinders(
                    ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "presets/layered"),
                    PackType.SERVER_DATA,
                    Component.literal("NeoGeo: Layered Worldgen Preset"),
                    PackSource.BUILT_IN,
                    true,
                    Pack.Position.TOP
            );
        }


    }
}