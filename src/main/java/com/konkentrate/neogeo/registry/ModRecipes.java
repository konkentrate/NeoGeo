package com.konkentrate.neogeo.registry;

import com.konkentrate.neogeo.NeoGeo;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, NeoGeo.MODID);




    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}

