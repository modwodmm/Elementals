package com.modwodmm.elementals.items;


import com.modwodmm.elementals.Elementals;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item FLAME_SWORD = register("flame_sword", new FlameSword(ModToolMaterials.FLAME, 3, -2.4F, new Item.Settings()));
    public static final Item FROST_SWORD = register("frost_sword", new FrostSword(ModToolMaterials.FROST, 3, -2.4F, new Item.Settings()));

    public static void registerModItems(){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries ->{
            entries.add(FLAME_SWORD);
            entries.add(FROST_SWORD);
        }
        );
    }

    public static Item register(String name, Item item){
        Identifier itemIdentifier = new Identifier(Elementals.MOD_ID, name);
        return Registry.register(Registries.ITEM, itemIdentifier, item);
    }
}
