package coffeemaker.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import coffeemaker.exceptions.RecipeException;

public class RecipeTest {
    private Recipe recipe;

    @BeforeEach
    public void setUp() {
        // add setup here
        recipe = new Recipe();
        recipe.setName("Test Recipe");
        recipe.setPrice("10");
        recipe.setAmtCoffee("2");
        recipe.setAmtMilk("1");
        recipe.setAmtSugar("1");
        recipe.setAmtChocolate("1");
    }

    @Test
    @DisplayName("Test getName method")
    public void testGetName() {
        assertEquals("Test Recipe", recipe.getName());
    }

    @Test
    @DisplayName("Test setName method")
    public void testSetName() {
        recipe.setName("Coffee");
        assertEquals("Coffee", recipe.getName());
    }

    @Test
    @DisplayName("Test setName with null")
    public void testSetNameWithNull() {
        recipe.setName(null);
        assertEquals("Test Recipe", recipe.getName());
    }

    @Test
    @DisplayName("Test setName with blank name")
    public void testSetNameWithBlank() {
        recipe.setName("");
        assertEquals("Test Recipe", recipe.getName());
    }

    @Test
    @DisplayName("Test getPrice method")
    public void testGetPrice() {
        assertEquals(10, recipe.getPrice());
    }

    @Test
    @DisplayName("Test setPrice method")
    public void testSetPrice() {
        recipe.setPrice("5");
        assertEquals(5, recipe.getPrice());
    }

    @Test
    @DisplayName("Test setPrice with invalid input")
    public void testSetPriceWithInvalidInput() {
        assertThrows(RecipeException.class, () -> recipe.setPrice("invalid"));
    }

    @Test
    @DisplayName("Test setPrice with negative input")
    public void testSetPriceWithNegativeInput() {
        assertThrows(RecipeException.class, () -> recipe.setPrice("-5"));
    }

    @Test
    @DisplayName("Test setPrice with zero")
    public void testSetPriceWithZero() {
        assertThrows(RecipeException.class, () -> recipe.setPrice("0"));
    }

    @Test
    @DisplayName("Test setPrice with null input")
    public void testSetPriceWithNullInput() {
        assertThrows(NullPointerException.class, () -> recipe.setPrice(null));
    }

    @Test
    @DisplayName("Test getAmtCoffee method")
    public void testGetAmtCoffee() {
        assertEquals(2, recipe.getAmtCoffee());
    }

    @Test
    @DisplayName("Test setAmtCoffee method")
    public void testSetAmtCoffee() {    
        recipe.setAmtCoffee("3");
        assertEquals(3, recipe.getAmtCoffee());
    }

    @Test
    @DisplayName("Test setAmtCoffee with invalid input")
    public void testSetAmtCoffeeWithInvalidInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtCoffee("invalid"));
    }

    @Test
    @DisplayName("Test setAmtCoffee with negative input")
    public void testSetAmtCoffeeWithNegativeInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtCoffee("-3"));
    }

    @Test
    @DisplayName("Test setAmtCoffee with zero")
    public void testSetAmtCoffeeWithZero() throws RecipeException {
        assertThrows(RecipeException.class, () -> recipe.setAmtCoffee("0"));
    }

    @Test
    @DisplayName("Test setAmtCoffee with null input")   
    public void testSetAmtCoffeeWithNullInput() {
        assertThrows(NullPointerException.class, () -> recipe.setAmtCoffee(null));
    }

    @Test
    @DisplayName("Test getAmtMilk method")
    public void testGetAmtMilk() {
        assertEquals(1, recipe.getAmtMilk());
    }

    @Test
    @DisplayName("Test setAmtMilk method")
    public void testSetAmtMilk() {
        recipe.setAmtMilk("2");
        assertEquals(2, recipe.getAmtMilk());
    }

    @Test
    @DisplayName("Test setAmtMilk with invalid input")
    public void testSetAmtMilkWithInvalidInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtMilk("invalid"));
    }

    @Test
    @DisplayName("Test setAmtMilk with negative input")
    public void testSetAmtMilkWithNegativeInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtMilk("-2"));
    }

    @Test
    @DisplayName("Test setAmtMilk with zero")
    public void testSetAmtMilkWithZero() throws RecipeException {
        assertThrows(RecipeException.class, () -> recipe.setAmtMilk("0"));
    }

    @Test
    @DisplayName("Test setAmtMilk with null input")
    public void testSetAmtMilkWithNullInput() {
        assertThrows(NullPointerException.class, () -> recipe.setAmtMilk(null));
    }

    @Test
    @DisplayName("Test getAmtSugar method")
    public void testGetAmtSugar() {
        assertEquals(1, recipe.getAmtSugar());
    }

    @Test
    @DisplayName("Test setAmtSugar method")
    public void testSetAmtSugar() {
        recipe.setAmtSugar("2");
        assertEquals(2, recipe.getAmtSugar());
    }

    @Test
    @DisplayName("Test setAmtSugar with invalid input")
    public void testSetAmtSugarWithInvalidInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtSugar("invalid"));
    }

    @Test
    @DisplayName("Test setAmtSugar with negative input")
    public void testSetAmtSugarWithNegativeInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtSugar("-2"));
    }

    @Test
    @DisplayName("Test setAmtSugar with zero")
    public void testSetAmtSugarWithZero() throws RecipeException {
        assertThrows(RecipeException.class, () -> recipe.setAmtSugar("0"));
    }

    @Test
    @DisplayName("Test setAmtSugar with null input")
    public void testSetAmtSugarWithNullInput() {
        assertThrows(NullPointerException.class, () -> recipe.setAmtSugar(null));
    }

    @Test
    @DisplayName("Test getAmtChocolate method")
    public void testGetAmtChocolate() {
        assertEquals(1, recipe.getAmtChocolate());
    }

    @Test
    @DisplayName("Test setAmtChocolate method")
    public void testSetAmtChocolate() {
        recipe.setAmtChocolate("2");
        assertEquals(2, recipe.getAmtChocolate());
    }

    @Test
    @DisplayName("Test setAmtChocolate with invalid input")
    public void testSetAmtChocolateWithInvalidInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtChocolate("invalid"));
    }

    @Test
    @DisplayName("Test setAmtChocolate with negative input")
    public void testSetAmtChocolateWithNegativeInput() {
        assertThrows(RecipeException.class, () -> recipe.setAmtChocolate("-2"));
    }

    @Test
    @DisplayName("Test setAmtChocolate with zero")  
    public void testSetAmtChocolateWithZero() throws RecipeException {
        assertThrows(RecipeException.class, () -> recipe.setAmtChocolate("0"));
    }

    @Test
    @DisplayName("Test setAmtChocolate with null input")
    public void testSetAmtChocolateWithNullInput() {
        assertThrows(NullPointerException.class, () -> recipe.setAmtChocolate(null));
    }

    @Test
    @DisplayName("Test toString method")
    public void testToString() {
        String expected = "Recipe{Test Recipe}";
        assertEquals(expected, recipe.toString());
    }

    @Test
    @DisplayName("Test hashCode method")
    public void testHashCode() {
        assertEquals(recipe.hashCode(), recipe.hashCode());
    }

    @Test
    @DisplayName("Test equals method")
    public void testEquals() {
        Recipe anotherRecipe = new Recipe();
        anotherRecipe.setName("Test Recipe");
        assertTrue(recipe.equals(anotherRecipe));
    }

    @Test
    @DisplayName("Test equals method with different object")
    public void testEqualsWithDifferentObject() {
        String notARecipe = "Not a Recipe";
        assertTrue(!recipe.equals(notARecipe));
    }

    @Test
    @DisplayName("Test equals method with null")
    public void testEqualsWithNull() {
        assertTrue(!recipe.equals(null));
    }

    @Test
    @DisplayName("Test equals method with different name")  
    public void testEqualsWithDifferentName() {
        Recipe anotherRecipe = new Recipe();
        anotherRecipe.setName("Different Recipe");
        assertTrue(!recipe.equals(anotherRecipe));
    }
    
}