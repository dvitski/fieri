package cc.dvitski.fieri.client

class Objective(
    var type: ObjectiveType,
    var description: String,
    var completed: Boolean = false,
    children: Collection<Objective> = emptyList(),
) {
    private val children: MutableSet<Objective> = children.toMutableSet()

    fun addChild(objective: Objective): Objective {
        if (objective == this) {
            throw IllegalArgumentException("Cannot add self as a child objective")
        }

        children.add(objective)
        return this
    }

    fun collectChildren(): Set<Objective> {
        return children
    }
}
