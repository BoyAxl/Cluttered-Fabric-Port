package net.redchujelly.cluttered.setup;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.redchujelly.cluttered.platform.RegistryObject;

import java.util.List;
import java.util.Map;

public class ChestLootRegistration {
    private static final List<RegistryObject<Block>> SAPLINGS = List.of(
            BlockRegistration.WILLOW_SAPLING,
            BlockRegistration.POPLAR_SAPLING,
            BlockRegistration.CRABAPPLE_SAPLING,
            BlockRegistration.SYCAMORE_SAPLING,
            BlockRegistration.MAPLE_SAPLING,
            BlockRegistration.BLUE_MUSHROOM_SAPLING,
            BlockRegistration.RED_MUSHROOM_SAPLING
    );

    private static final Map<ResourceKey<LootTable>, SaplingLoot> SAPLING_LOOT = Map.of(
            BuiltInLootTables.SIMPLE_DUNGEON, new SaplingLoot(0.18f, 4),
            BuiltInLootTables.SPAWN_BONUS_CHEST, new SaplingLoot(0.15f, 2),
            BuiltInLootTables.VILLAGE_PLAINS_HOUSE, new SaplingLoot(0.12f, 3),
            BuiltInLootTables.VILLAGE_TAIGA_HOUSE, new SaplingLoot(0.12f, 3),
            BuiltInLootTables.VILLAGE_SAVANNA_HOUSE, new SaplingLoot(0.12f, 3),
            BuiltInLootTables.VILLAGE_DESERT_HOUSE, new SaplingLoot(0.10f, 3),
            BuiltInLootTables.VILLAGE_SNOWY_HOUSE, new SaplingLoot(0.10f, 3),
            BuiltInLootTables.ABANDONED_MINESHAFT, new SaplingLoot(0.09f, 3),
            BuiltInLootTables.SHIPWRECK_SUPPLY, new SaplingLoot(0.09f, 3)
    );

    // One extra pool per sapling, so each one rolls on its own and the chest's existing pools stay untouched.
    public static void register() {
        LootTableEvents.MODIFY.register((key, table, source, registries) -> {
            SaplingLoot loot = SAPLING_LOOT.get(key);
            if (loot == null) {
                return;
            }
            for (RegistryObject<Block> sapling : SAPLINGS) {
                table.withPool(LootPool.lootPool()
                        .when(LootItemRandomChanceCondition.randomChance(loot.chance()))
                        .add(LootItem.lootTableItem(sapling.get())
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, loot.maxCount())))));
            }
        });
    }

    private record SaplingLoot(float chance, int maxCount) {
    }
}
