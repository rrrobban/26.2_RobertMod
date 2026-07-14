package com.robert.robertmod.init;

import com.robert.robertmod.services.Services;
import com.robert.robertmod.services.util.RegistryHandle;
import net.minecraft.world.item.Item;

public final class ModItems {
    private ModItems() {
    }

    public static void load(){

    }

    public static final RegistryHandle<Item> LEASH_ITEM = Services.REGISTRY.registerItem("leash_item",
            properties -> new Item(properties.stacksTo(32)));

    public static final RegistryHandle<Item> LEASH_ITEM2 = Services.REGISTRY.registerItem("leash_item2",
            Item::new);
}
