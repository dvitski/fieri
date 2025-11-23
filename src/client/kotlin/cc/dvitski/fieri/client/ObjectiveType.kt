package cc.dvitski.fieri.client

import cc.dvitski.fieri.Fieri
import net.minecraft.resources.ResourceLocation

enum class ObjectiveType(val id: String) {
    REQUIRED("required"),
    OPTIONAL("optional"),
    WARNING("warning");

    val textureLocation: ResourceLocation = ObjectiveHudElement.createObjectiveIconTexture(id)
}
