package com.example.potionofbadomen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
        DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, PotionOfBadOmen.MOD_ID);

    public static final Holder<MobEffect> LOOT_EFFECT = MOB_EFFECTS.register(
        "loot",
        () -> new LootEffect(MobEffectCategory.BENEFICIAL, 0x0b6138)
    );
}
