package com.example.potionofbadomen;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(PotionOfBadOmen.MOD_ID)
public class PotionOfBadOmen {
    public static final String MOD_ID = "potionofbadomen";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public PotionOfBadOmen(IEventBus modBus) {
        LOGGER.info("御机嫌よう，即将开始注册物品");

        ModEffects.MOB_EFFECTS.register(modBus);
        ModPotions.POTIONS.register(modBus);

        NeoForge.EVENT_BUS.register(ModEvents.class);
    }
}
