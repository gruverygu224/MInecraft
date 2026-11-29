package com.example.soulreaper;

import java.util.function.Function;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final ToolMaterial SOUL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1800, 8.0f, 3.0f, 15, ItemTags.DIAMOND_TOOL_MATERIALS);

    public static final Item SOUL_REAPER = register("soul_reaper",
            SoulReaperItem::new,
            new Item.Settings().sword(SOUL_MATERIAL, 3.0f, -2.4f));

    // ---- ゾンビ ----
    public static final Item ZOMBIE_SOUL_FRAGMENT = register("zombie_soul_fragment",
            Item::new, new Item.Settings());
    public static final Item ZOMBIE_SOUL = register("zombie_soul",
            s -> new SoulItem(s, EntityType.ZOMBIE), new Item.Settings().maxCount(1));

    // 他のMobを増やす場合は、上の2行をコピーして EntityType を変えるだけ

    private static Item register(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(SoulReaperMod.MOD_ID, name));
        return Registry.register(Registries.ITEM, key, factory.apply(settings.registryKey(key)));
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(e -> e.add(SOUL_REAPER));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(e -> {
            e.add(ZOMBIE_SOUL_FRAGMENT);
            e.add(ZOMBIE_SOUL);
        });
    }
}
