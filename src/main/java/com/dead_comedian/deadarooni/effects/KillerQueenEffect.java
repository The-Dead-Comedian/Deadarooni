package com.dead_comedian.deadarooni.effects;

import com.dead_comedian.deadarooni.registries.DeadarooniDamageTypes;
import com.dead_comedian.deadarooni.registries.DeadarooniEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.List;

public class KillerQueenEffect extends MobEffect {

    public KillerQueenEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEffectAdded(LivingEntity livingEntity, int amplifier) {
        Level level = livingEntity.level();
        if (level instanceof ServerLevel serverLevel) {
            List<ServerPlayer> serverPlayerList = serverLevel.players();
            for (ServerPlayer serverPlayer : serverPlayerList) {
                if (serverPlayer.getStringUUID().equals("3812bf38-6cd3-4b56-a23b-82c0edc8261e")) {
                    if (level.getRandom().nextInt() % 2 == 0) {
                        Holder<DamageType> damageType = level.registryAccess()
                                .registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(DeadarooniDamageTypes.DYLAN_1);

                        serverPlayer.hurt(new DamageSource(damageType, serverPlayer, livingEntity), 99999);
                    } else {
                        Holder<DamageType> damageType = level.registryAccess()
                                .registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(DeadarooniDamageTypes.DYLAN_2);

                        serverPlayer.hurt(new DamageSource(damageType, serverPlayer, livingEntity), 99999);

                    }

                    livingEntity.removeEffect(DeadarooniEffects.KILLER_QUEEN);
                }
            }
        }
        super.onEffectAdded(livingEntity, amplifier);
    }
}
