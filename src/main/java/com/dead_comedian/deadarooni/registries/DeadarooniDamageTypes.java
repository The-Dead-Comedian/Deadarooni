package com.dead_comedian.deadarooni.registries;

import com.dead_comedian.deadarooni.Deadarooni;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

    public class DeadarooniDamageTypes {
        public static final ResourceKey<DamageType> DYLAN_1 =
                ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(Deadarooni.MOD_ID, "dylan_1"));

        public static final ResourceKey<DamageType> DYLAN_2 =
                ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(Deadarooni.MOD_ID, "dylan_2"));

    }
