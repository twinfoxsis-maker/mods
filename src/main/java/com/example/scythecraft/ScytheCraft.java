package com.example.scythecraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/** Main entry point for the Scythecraft mod. */
public final class ScytheCraft implements ModInitializer {
    public static final String MOD_ID = "scythecraft";

    public static final Item SCYTHE = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "scythe"),
            new ScytheItem(new Item.Settings())
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT)
                .register(entries -> entries.add(SCYTHE));
    }
}
