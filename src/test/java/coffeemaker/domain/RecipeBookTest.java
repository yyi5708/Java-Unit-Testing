package coffeemaker.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RecipeBookTest {
    private RecipeBook testbook;
    private Recipe testrecipe;

    @BeforeEach
    void setUp() {
        testbook = new RecipeBook();
        testrecipe = new Recipe();
        testrecipe.setName("Coffee");
    }

    @Test
     @DisplayName("Tests RecipeBook for four empty spots")
    void FourEmptySpotsTest() {
        Recipe[] recipes = testbook.getRecipes();
        assertEquals(4, recipes.length);
        assertNull(recipes[0]);
        assertNull(recipes[1]);
        assertNull(recipes[2]);
        assertNull(recipes[3]);
    }

    @Test
    @DisplayName("Tests addRecipe method for the first recipe")
    void addRecipe_ToFirstSlotTest() {
        boolean added = testbook.addRecipe(testrecipe);
        assertTrue(added);
        assertEquals("Coffee", testbook.getRecipes()[0].getName());
    }

     @Test
     @DisplayName("Tests addRecipe for duplicate recipe so it returns false")
    void addRecipe_duplicateFalseTest() {
        testbook.addRecipe(testrecipe);
        boolean addedAgain = testbook.addRecipe(testrecipe);
        assertFalse(addedAgain);
    }

    @Test
    @DisplayName("Tests deleteRecipe method by returning the name of a deleted recipe")
    void deleteRecipe_RecipeReturnsNameTest() {
        testbook.addRecipe(testrecipe);
        String deletedName = testbook.deleteRecipe(0);
        assertEquals("Coffee", deletedName);
    }

    @Test
    @DisplayName("Tests deleteRecipe on a empty spot")
    void deleteRecipe_emptyNullTest() {
        String deletedName = testbook.deleteRecipe(0);
        assertNull(deletedName);
    }

    @Test
     @DisplayName("Tests addRecipe after deleting a recipe")
    void deleteRecipe_AddingRecipeTest() {
        Recipe ex1 = new Recipe();
        ex1.setName("Apple");
        Recipe ex2 = new Recipe();
        ex2.setName("Butter");
        testbook.addRecipe(ex1);
        testbook.deleteRecipe(0);
        testbook.addRecipe(ex2);
        assertEquals("Butter", testbook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Tests replaceRecipe method")
    void replaceRecipe_SaveRecipe() {
        Recipe oldRecipe = new Recipe();
        oldRecipe.setName("Old pie");
        Recipe newRecipe = new Recipe();
        newRecipe.setName("New pie");
        testbook.addRecipe(oldRecipe);
        testbook.replaceRecipe(0, newRecipe);
        assertEquals("New pie", testbook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Tests getRecipe method for a single recipe")
    void getRecipes_singleSpot(){
        Recipe bRecipe= new Recipe();
        bRecipe.setName("lemon pie");
        testbook.addRecipe(bRecipe);
        Recipe[] recipes = testbook.getRecipes();
        assertEquals(bRecipe, recipes[0]);
    }

    @Test
    @DisplayName("Test replaceRecipe on empty spot returns null")
    void replaceRecipe_ReturnNullTest() {
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Nothing");
        String result = testbook.replaceRecipe(0, newRecipe);
        assertNull(result);
    }

    @Test
    @DisplayName("Test addRecipe when recipe book is full returns false")
    void addRecipe_FullReturnFalseTest() {
        Recipe r1 = new Recipe(); r1.setName("R1");
        Recipe r2 = new Recipe(); r2.setName("R2");
        Recipe r3 = new Recipe(); r3.setName("R3");
        Recipe r4 = new Recipe(); r4.setName("R4");
        Recipe r5 = new Recipe(); r5.setName("R5");
        testbook.addRecipe(r1);
        testbook.addRecipe(r2);
        testbook.addRecipe(r3);
        testbook.addRecipe(r4);
        boolean added = testbook.addRecipe(r5);
        assertFalse(added);
}

    @Test
    @DisplayName("Tests max recipes")
    void max_fourRecipes() {
        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("R" + i);
            assertTrue(testbook.addRecipe(r));
        }
        Recipe[] recipes = testbook.getRecipes();
        assertEquals("R3", recipes[3].getName());
    }

    @Test
    @DisplayName("Tests multiple recipes")
    void multipleRecipes() {
        Recipe r1 = new Recipe(); r1.setName("A");
        Recipe r2 = new Recipe(); r2.setName("B");
        testbook.addRecipe(r1);
        testbook.addRecipe(r2);
        Recipe[] recipes = testbook.getRecipes();
        assertEquals("A", recipes[0].getName());
        assertEquals("B", recipes[1].getName());
    }


}
