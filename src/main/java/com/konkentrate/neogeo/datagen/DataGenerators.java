package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = NeoGeo.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        // No data generators needed - all worldgen features and blocks/items are managed via datapacks and KubeJS
    }
}
