package com.example.potionofbadomen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
        DeferredRegister.create(BuiltInRegistries.POTION, PotionOfBadOmen.MOD_ID);

    public static final Holder<Potion> LOOT_POTION = POTIONS.register(
        "loot",
        () -> new Potion("loot", new MobEffectInstance(ModEffects.LOOT_EFFECT, 2000))
    );
}
