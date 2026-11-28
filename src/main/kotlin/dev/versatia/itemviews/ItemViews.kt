package dev.versatia.itemviews

import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.inventory.Inventory

/**
 * Items as each player sees them. The module renders the items whose persistent data holds a key a plugin
 * [register]ed through that plugin's [ItemView], in the packets each player receives, and the items on the server never
 * change: a creative player who sends one back sends the item, not its look. Inject it: every plugin gets its own, and
 * what a plugin registered and attached goes when it stops. Call it on the server thread.
 */
interface ItemViews {
    /**
     * Shows every item whose persistent data holds [key] through [view], to each player apart: in their inventory, on
     * their cursor, in the windows they open and among the trades of merchants. A key has one view; a key another
     * plugin registered fails, naming that plugin.
     */
    fun register(key: NamespacedKey, view: ItemView)

    /**
     * Hands [context] to the views while a player has [inventory] open, as the window they see items in, such as a
     * smith's: the items of that window and of their own inventory below it. It replaces what was attached to
     * [inventory] before and goes with the inventory.
     */
    fun attach(inventory: Inventory, context: Any)

    /**
     * Renders again everything [viewer] sees, after something a view reads of them changed. The module keeps the
     * looks it got for a player until then, so a look depends only on the item, the context and what your plugin
     * keeps of the viewer.
     */
    fun refresh(viewer: Player)
}
