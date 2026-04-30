package coffeemaker.domain;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import coffeemaker.domain.Inventory;
import coffeemaker.domain.Recipe;
import coffeemaker.exceptions.InventoryException;

public class InventoryTest {

    @Test
    public void testGetCoffe() {
        Inventory inventory = new Inventory();
        assertEquals(15, inventory.getCoffee());
    }

    @Test
    public void testSetCoffeePositiveValue() {
        Inventory inventory = new Inventory();
        inventory.setCoffee(25);
        assertEquals(25, inventory.getCoffee());
    }

    @Test
    public void testSetCoffeeNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.setCoffee(-25));
        assertEquals("Units of coffee must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddCoffeePositiveValue() {
        Inventory inventory = new Inventory();
        inventory.addCoffee("10");
        assertEquals(25, inventory.getCoffee());
    }

    @Test
    public void testAddCoffeeNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addCoffee("-25"));
        assertEquals("Units of coffee must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddCoffeeNonNumericValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addCoffee("coffee"));
        assertEquals("Units of coffee must be a positive integer", exception.getMessage());
    }

    @Test
    public void testGetMilk() {
        Inventory inventory = new Inventory();
        assertEquals(15, inventory.getMilk());
    }

    @Test
    public void testSetMilkPositiveValue() {
        Inventory inventory = new Inventory();
        inventory.setMilk(25);
        assertEquals(25, inventory.getMilk());
    }

    @Test
    public void testSetMilkNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.setMilk(-25));
        assertEquals("Units of milk must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddMilkPositiveValue() {
        Inventory inventory = new Inventory();
        inventory.addMilk("10");
        assertEquals(25, inventory.getMilk());
    }

    @Test
    public void testAddMilkNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addMilk("-25"));
        assertEquals("Units of milk must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddMilkNonNumericValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addMilk("milk"));
        assertEquals("Units of milk must be a positive integer", exception.getMessage());
    }

    @Test
    public void testGetSugar() {
        Inventory inventory = new Inventory();
        assertEquals(15, inventory.getSugar());
    }

    @Test
    public void testSetSugarPositiveValue() {
        Inventory inventory = new Inventory();
        inventory.setSugar(25);
        assertEquals(25, inventory.getSugar());
    }

    @Test
    public void testSetSugarNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.setSugar(-25));
        assertEquals("Units of sugar must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddSugarPositiveValue() {
        Inventory inventory = new Inventory();
        inventory.addSugar("10");
        assertEquals(25, inventory.getSugar());
    }

    @Test
    public void testAddSugarNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addSugar("-25"));
        assertEquals("Units of sugar must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddSugarNonNumericValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addSugar("sugar"));
        assertEquals("Units of sugar must be a positive integer", exception.getMessage());
    }

    @Test
    public void testGetChocolate() {
        Inventory inventory = new Inventory();
        assertEquals(15, inventory.getChocolate());
    }

    @Test
    public void testSetChocolatePositiveValue() {
        Inventory inventory = new Inventory();
        inventory.setChocolate(25);
        assertEquals(25, inventory.getChocolate());
    }

    @Test
    public void testSetChocolateNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.setChocolate(-25));
        assertEquals("Units of chocolate must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddChocolatePositiveValue() {
        Inventory inventory = new Inventory();
        inventory.addChocolate("10");
        assertEquals(25, inventory.getChocolate());
    }

    @Test
    public void testAddChocolateNegativeValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addChocolate("-25"));
        assertEquals("Units of chocolate must be a positive integer", exception.getMessage());
    }

    @Test
    public void testAddChocolateNonNumericValue() {
        Inventory inventory = new Inventory();
        InventoryException exception = assertThrows(InventoryException.class, () -> inventory.addChocolate("chocolate"));
        assertEquals("Units of chocolate must be a positive integer", exception.getMessage());
    }

    @Test
    public void testEnoughIngredientsPositiveValue() {
        Inventory inventory = new Inventory();
        Recipe recipe = new Recipe();
        recipe.setAmtCoffee("10");
        recipe.setAmtMilk("10");
        recipe.setAmtSugar("10");
        recipe.setAmtChocolate("10");
        assertTrue(inventory.enoughIngredients(recipe));
    }

    @Test
    public void testEnoughIngredientsNegativeValue() {
        Inventory inventory = new Inventory();
        Recipe recipe = new Recipe();
        recipe.setAmtCoffee("25");
        recipe.setAmtMilk("25");
        recipe.setAmtSugar("25");
        recipe.setAmtChocolate("25");
        assertFalse(inventory.enoughIngredients(recipe));
    }

    @Test
    public void testUseIngredientsPositiveValue() {
        Inventory inventory = new Inventory();
        Recipe recipe = new Recipe();
        recipe.setAmtCoffee("15");
        recipe.setAmtMilk("15");
        recipe.setAmtSugar("15");
        recipe.setAmtChocolate("15");
        assertTrue(inventory.useIngredients(recipe));
        assertEquals(0, inventory.getCoffee());
        assertEquals(0, inventory.getMilk());
        assertEquals(0, inventory.getSugar());
        assertEquals(0, inventory.getChocolate());
    }

    @Test
    public void testUseIngredientsNegativeValue() {
        Inventory inventory = new Inventory();
        Recipe recipe = new Recipe();
        recipe.setAmtCoffee("25");
        recipe.setAmtMilk("25");
        recipe.setAmtSugar("25");
        recipe.setAmtChocolate("25");
        assertFalse(inventory.useIngredients(recipe));
        assertEquals(15, inventory.getCoffee());
        assertEquals(15, inventory.getMilk());
        assertEquals(15, inventory.getSugar());
        assertEquals(15, inventory.getChocolate());
    }

    @Test
    public void testToStringBeforeUpdate() {
        Inventory inventory = new Inventory();
        assertEquals("Coffee: 15\n" + "Milk: 15\n" + "Sugar: 15\n" + "Chocolate: 15\n", inventory.toString());
    }

    @Test
    public void testToStringAfterUpdate() {
        Inventory inventory = new Inventory();
        inventory.setCoffee(25);
        inventory.setMilk(25);
        inventory.setSugar(25);
        inventory.setChocolate(25);
        assertEquals("Coffee: 25\n" + "Milk: 25\n" + "Sugar: 25\n" + "Chocolate: 25\n", inventory.toString());
    }

}
