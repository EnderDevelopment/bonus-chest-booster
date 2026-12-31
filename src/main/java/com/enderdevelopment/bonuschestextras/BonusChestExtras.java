package com.enderdevelopment.bonuschestextras;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;

public class BonusChestExtras implements ModInitializer {

    @Override
    public void onInitialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (key != BuiltInLootTables.SPAWN_BONUS_CHEST) {
                return;
            }
            // One extra pool per item, each with a single guaranteed entry,
            // so both items always appear and all standard loot is kept.
            tableBuilder.pool(LootPool.lootPool()
                    .add(LootItem.lootTableItem(Items.MOSS_BLOCK))
                    .build());
            tableBuilder.pool(LootPool.lootPool()
                    .add(LootItem.lootTableItem(Items.LAVA_BUCKET))
                    .build());
        });
    }
}
