package com.robert.robertmod.init;

import com.robert.robertmod.services.Services;
import com.robert.robertmod.services.util.BlockWithItemRegistryHandle;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

public final class ModBlocks {
    private ModBlocks(){
    }
    public static void load(){

    }
    public static final BlockWithItemRegistryHandle<Block> KRK_BLOCK = Services.REGISTRY.registerBlockWithItem("krk_block",
            properties -> new Block(properties.strength(3.0F, 15.0F).requiresCorrectToolForDrops()),
            (block, properties) -> new BlockItem(block, properties.stacksTo(16)));

            //(block, properties) -> new BlockItem((block, properties)));
}
