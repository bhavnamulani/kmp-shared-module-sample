package dev.bhavna.sharedcart

data class Item(val id: Long, val name: String, val bought: Boolean = false)
data class ShoppingList(val items: List<Item> = emptyList(), val nextId: Long = 1) {
    fun add(raw: String): ShoppingList {
        val name = raw.trim()
        if (name.isBlank() || items.any { it.name.equals(name, ignoreCase = true) }) return this
        return copy(items = items + Item(nextId, name), nextId = nextId + 1)
    }
    fun toggle(id: Long) = copy(items = items.map { if (it.id == id) it.copy(bought = !it.bought) else it })
    fun remove(id: Long) = copy(items = items.filterNot { it.id == id })
    val remaining: Int get() = items.count { !it.bought }
}
expect fun platformName(): String
