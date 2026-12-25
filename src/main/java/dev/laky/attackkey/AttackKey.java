package dev.laky.attackkey;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AttackKey implements ModInitializer {
    public static final String MOD_ID = "attackkey";
    public static final double ATTACK_REACH = 3.7D;
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Attack Key cargado. Alcance configurado: {} bloques.", ATTACK_REACH);
    }
}
