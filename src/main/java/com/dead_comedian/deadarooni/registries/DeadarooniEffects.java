package com.dead_comedian.deadarooni.registries;

import com.dead_comedian.deadarooni.Deadarooni;
import com.dead_comedian.deadarooni.effects.KillerQueenEffect;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DeadarooniEffects {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, Deadarooni.MOD_ID);


    public static final DeferredHolder<MobEffect, KillerQueenEffect> KILLER_QUEEN = MOB_EFFECTS.register("killer_queen",
            () -> new KillerQueenEffect(MobEffectCategory.NEUTRAL, 0x36ebab));


    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }

}
