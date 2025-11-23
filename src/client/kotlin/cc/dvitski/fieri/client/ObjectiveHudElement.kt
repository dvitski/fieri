package cc.dvitski.fieri.client

import cc.dvitski.fieri.Fieri
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
import net.minecraft.ChatFormatting
import net.minecraft.client.DeltaTracker
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.FontDescription
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.CommonColors
import kotlin.math.sin

class ObjectiveHudElement : HudElement {
    private var tick: Float = 0.0f

    override fun render(context: GuiGraphics, deltaTracker: DeltaTracker) {
        tick += deltaTracker.realtimeDeltaTicks

        val pose = context.pose()

        val objectives = listOf(
            Objective(ObjectiveType.OPTIONAL, "What must've happened?", true),
            Objective(ObjectiveType.REQUIRED, "Do something", children = listOf(
                Objective(ObjectiveType.OPTIONAL, "What must've happened?", true, listOf(
                    Objective(ObjectiveType.OPTIONAL, "What must've happened?", true)
                ))
            )),
            Objective(ObjectiveType.WARNING, "Damn daniel"),
            Objective(ObjectiveType.OPTIONAL, "What must've happened?"),
            Objective(ObjectiveType.REQUIRED, "The other thing", true),
            Objective(ObjectiveType.WARNING, "Wow", true),
            Objective(ObjectiveType.OPTIONAL, "I was crazy once"),
            Objective(ObjectiveType.REQUIRED, "The other thing", true),
            Objective(ObjectiveType.WARNING, "Damn daniel"),
        )

        val renderedObjectives = objectives
            .sortedBy { it.type.ordinal }
            .flatMap(RenderedObjective::flatten)

        val minecraft = Minecraft.getInstance()
        val font = minecraft.font

        renderedObjectives.forEachIndexed { i, objective ->
            pose.pushMatrix()

            // pose.translate(0.0f, sin(tick / 10) * 10)

            val spriteWidth = 12
            val spriteHeight = 12
            val x = 5 + objective.indent * 10
            val y = 5 + i * (spriteHeight + 2)

            val component = Component.literal(objective.description.uppercase())
                .withStyle { style ->
                    style.withFont(PINCH_FONT)
                }

            val texture = if (objective.completed) {
                component.withStyle(ChatFormatting.GRAY)
                COMPLETED_ICON_TEXTURE
            } else {
                objective.type.textureLocation
            }

            val textWidth = font.width(component)
            val textHeight = 5

            context.blitSprite(RenderPipelines.GUI_TEXTURED, texture, x, y, spriteWidth, spriteHeight)
            context.drawString(font, component, x + spriteWidth + 3, y + spriteHeight / 2 - textHeight, CommonColors.WHITE)

            pose.popMatrix()
        }
    }

    data class RenderedObjective(
        val type: ObjectiveType,
        val description: String,
        val completed: Boolean,
        val indent: Int,
    ) {
        companion object {
            fun create(objective: Objective, indent: Int = 0): RenderedObjective {
                return RenderedObjective(objective.type, objective.description, objective.completed, indent)
            }

            fun flatten(objective: Objective, indent: Int = 0): List<RenderedObjective> {
                return buildList {
                    add(create(objective, indent))
                    objective.collectChildren().forEach { child ->
                        addAll(flatten(child, indent + 1))
                    }
                }
            }
        }
    }

    companion object {
        val ID: ResourceLocation = ResourceLocation.fromNamespaceAndPath(Fieri.MOD_ID, "objectives")
        val PINCH_FONT = FontDescription.Resource(ResourceLocation.fromNamespaceAndPath(Fieri.MOD_ID, "pinch"))
        val COMPLETED_ICON_TEXTURE = createObjectiveIconTexture("completed")

        fun createObjectiveIconTexture(id: String): ResourceLocation {
            return ResourceLocation.fromNamespaceAndPath(Fieri.MOD_ID, "objective/$id")
        }
    }
}
