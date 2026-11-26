package com.example.parasiteking.item;

import com.example.parasiteking.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItems {
    public static Item ASSAULT_RIFLE, FLAMETHROWER, PHEROMONE_STAFF,
            PARASITE_CLAW, MUTANT_HEART;
    public static ItemGroup TAB;

    public static void register() {
        ASSAULT_RIFLE = reg("assault_rifle", new Item(new Item.Settings().maxCount(1)));
        FLAMETHROWER = reg("flamethrower", new Item(new Item.Settings().maxCount(1)));
        PHEROMONE_STAFF = reg("pheromone_staff", new PheromoneStaffItem(new Item.Settings().maxCount(1)));
        PARASITE_CLAW = reg("parasite_claw", new Item(new Item.Settings().maxCount(1)));
        MUTANT_HEART = reg("mutant_heart", new Item(new Item.Settings()));
        TAB = Registry.register(Registries.ITEM_GROUP, new Identifier("parasiteking", "parasiteking_tab"),
                FabricItemGroup.builder()
                        .displayName(Text.translatable("itemGroup.parasiteking.parasiteking_tab"))
                        .icon(() -> new ItemStack(MUTANT_HEART))
                        .entries((ctx, entries) -> {
                            entries.add(ASSAULT_RIFLE);
                            entries.add(FLAMETHROWER);
                            entries.add(PHEROMONE_STAFF);
                            entries.add(PARASITE_CLAW);
                            entries.add(MUTANT_HEART);
                            entries.add(ModBlocks.INFESTED_BIOMASS.asItem());
                            entries.add(ModBlocks.PARASITE_COCOON.asItem());
                            entries.add(ModBlocks.HIVE_TUNNEL_NODE.asItem());
                            entries.add(ModBlocks.MILITARY_BARRICADE.asItem());
                        }).build());
    }

    private static Item reg(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier("parasiteking", name), item);
    }
}
