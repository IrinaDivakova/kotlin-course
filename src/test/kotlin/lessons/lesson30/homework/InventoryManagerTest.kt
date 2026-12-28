package lessons.lesson30.homework

import org.example.lessons.lesson30.homework.InventoryManager
import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*
 class InventoryManagerTest {
  private val inventoryManager = InventoryManager(15)

  @Test
  fun getItemCount() =
   with(inventoryManager) {
    addItem("dress", 5)
   assertEquals(5, getItemCount("dress"))
  }
  @Test
  fun getMoreThanOneItemCount() =
   with(inventoryManager) {
    addItem("dress", 5)
    addItem("coat", 4)
    assertEquals(5, getItemCount("dress"))
    assertEquals(4, getItemCount("coat"))
   }

  @Test
  fun `should return zero if an inventory not exist`() =
   with(inventoryManager) {
    addItem("dress", 5)
    assertEquals(0, getItemCount("coat"))
   }

  @Test
  fun addItem() = with(inventoryManager) {
   addItem("1", 2)
   assertEquals(2, getItemCount("1"))
  }

  @Test
  fun addItems() = with(inventoryManager) {
   addItem("1", 2)
   addItem("2", 1)
   assertEquals(1, getItemCount("2"))
  }

  @Test
  fun fullItems() = with(inventoryManager) {
   addItem("1", 2)
   addItem("2", 3)
   assertEquals(3, getItemCount("2"))
  }

  @Test
  fun `should be thrown when inventory count more than capacity`(): Unit = with(inventoryManager) {
   addItem("1", 2)
   assertThrows(IllegalStateException::class.java) {
    addItem("2", 4)
   }
  }

  @Test
  fun itemShouldBeRemoved() = with(inventoryManager) {
   addItem("1", 2)
   removeItem("1", 2)
   assertEquals(0, getItemCount("1"))
  }

  @Test
  fun removeItemReturnTrueAfterItemRemoved() = with(inventoryManager) {
   addItem("1", 2)
   assertTrue { removeItem("1", 1) }
  }

  @Test
  fun removeItemReturnTrueAfterAllItemsRemoved() = with(inventoryManager) {
   addItem("1", 2)
   assertTrue { removeItem("1", 2) }
  }

  @Test
  fun itemNotRemovedIfItNotExist() = with(inventoryManager) {
   assertFalse { removeItem("1", 1) }
  }

  @Test
  fun itemNotRemovedIfInventoryQuantityLowerThanRemoving() = with(inventoryManager) {
   addItem("1", 1)
   assertFalse { removeItem("1", 2) }
  }

  @Test
  fun removeItemsPartially() = with(inventoryManager) {
   addItem("1", 5)
   removeItem("1", 2)
   assertEquals(3, getItemCount("1"))
  }
 }