package cc.dvitski.fieri.client

import cc.dvitski.fieri.Fieri.MOD_ID
import cc.dvitski.fieri.Fieri.MOD_NAME
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object FieriClient : ClientModInitializer {
    val logger: Logger = LoggerFactory.getLogger("$MOD_ID-client")

    override fun onInitializeClient() {
        logger.info("Initializing $MOD_NAME client")

        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, ObjectiveHudElement.ID, ObjectiveHudElement())
    }
}
