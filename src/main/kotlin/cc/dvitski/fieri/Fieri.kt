package cc.dvitski.fieri

import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object Fieri : ModInitializer {
    const val MOD_ID = "fieri"
    const val MOD_NAME = "Fieri"

    val logger: Logger = LoggerFactory.getLogger(MOD_ID)

    override fun onInitialize() {
        logger.info("Initializing $MOD_NAME")
    }

    fun <T : Any> Registry<T>.filterFieriMod(): List<T> {
        return filter { obj ->
            val location = getKey(obj)
            location?.namespace == MOD_ID
        }
    }
}
