package com.example.parasiteking.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static Block INFESTED_BIOMASS, PARASITE_COCOON, HIVE_TUNNEL_NODE, MILITARY_BARRICADE;

    public static void register() {
        INFESTED_BIOMASS = reg("infested_biomass", new Block(FabricBlockSettings.create().strength(1.5f)));
        PARASITE_COCOON = reg("parasite_cocoon", new ParasiteCocoonBlock(FabricBlockSettings.create().strength(2f).luminance(s -> 5)));
        HIVE_TUNNEL_NODE = reg("hive_tunnel_node", new HiveTunnelNodeBlock(FabricBlockSettings.create().strength(2f).luminance(s -> 3)));
        MILITARY_BARRICADE = reg("military_barricade", new Block(FabricBlockSettings.create().strength(3f)));
    }

    private static Block reg(String name, Block b) {
        Registry.register(Registries.BLOCK, new Identifier("parasiteking", name), b);
        Registry.register(Registries.ITEM, new Identifier("parasiteking", name), new BlockItem(b, new Item.Settings()));
        return b;
    }
}
