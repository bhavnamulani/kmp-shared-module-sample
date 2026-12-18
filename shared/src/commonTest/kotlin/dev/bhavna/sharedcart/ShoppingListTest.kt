package dev.bhavna.sharedcart
import kotlin.test.Test
import kotlin.test.assertEquals

class ShoppingListTest {
 @Test fun trimsAndRejectsDuplicates() {
   val list = ShoppingList().add(" Apples ").add("apples").add(" ")
   assertEquals(listOf("Apples"), list.items.map { it.name })
 }
 @Test fun toggleAndRemove() {
   val list = ShoppingList().add("Milk").add("Bread").toggle(1)
   assertEquals(1, list.remaining)
   assertEquals(listOf("Milk"), list.remove(2).items.map { it.name })
 }
}
