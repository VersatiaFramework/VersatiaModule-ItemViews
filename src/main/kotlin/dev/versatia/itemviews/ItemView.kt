package dev.versatia.itemviews

import net.kyori.adventure.text.Component
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack

/**
 * How a family of items looks to each player, registered with [ItemViews.register]; implementations are named after the
 * items they show and end in `View`.
 */
fun interface ItemView {
    /**
     * How [viewer] sees [item] in the window they have open, to which a plugin attached [context] (null for none); null
     * shows the item as it is. [item] is a copy of one item of the stack, and a look never depends on the amount. Runs on
     * any thread, whenever the module has no look of the item for the viewer yet: cheap, thread-safe, no I/O, reading
     * only the item, the context and what your plugin worked out on the server thread.
     */
    fun look(item: ItemStack, viewer: Player, context: Any?): ItemLook?
}

/** What a view shows of an item instead of its own: its [name] and the lines of its [lore], each null to keep the item's own. */
data class ItemLook(val name: Component? = null, val lore: List<Component>? = null)
