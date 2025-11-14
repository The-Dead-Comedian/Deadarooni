package com.dead_comedian.deadarooni.registries;

import com.dead_comedian.deadarooni.Deadarooni;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class DeadarooniItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, Deadarooni.MOD_ID);

    public static final Supplier<SwordItem> GUAN_DAO = ITEMS.register("guan_dao", (properties) -> new
            SwordItem(Tiers.DIAMOND, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.DIAMOND, 9, -2F))));

    public static final Supplier<Item> GILDED_BONE = ITEMS.register("gilded_bone", () -> new
            Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
