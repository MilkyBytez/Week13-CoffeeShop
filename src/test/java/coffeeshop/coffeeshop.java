package coffeeshop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// You do not change this file. Copy it into src/test/java/coffeeshop/ in YOUR coffee-shop
// project, then run it with the green arrow next to the class name.
// Step 1 checks MenuItem.

class MenuItemTest {

    @Test
    void keepsItsName() {
        MenuItem item = new MenuItem("Bagel", 2.75);
        assertEquals("Bagel", item.getName());
    }

    @Test
    void keepsItsPrice() {
        MenuItem item = new MenuItem("Bagel", 2.75);
        assertEquals(2.75, item.getPrice(), 0.001);
    }

    @Test
    void isNotADrink() {
        assertFalse(new MenuItem("Bagel", 2.75).isDrink());
    }

    @Test
    void toStringShowsNameAndPriceWithTwoDecimals() {
        assertEquals("Bagel - $2.75", new MenuItem("Bagel", 2.75).toString());
        assertEquals("Cookie - $1.50", new MenuItem("Cookie", 1.5).toString());
        assertEquals("Water - $1.00", new MenuItem("Water", 1).toString());
    }
}
class DrinkTest {

    @Test
    void isAMenuItem() {
        MenuItem item = new Drink("Latte", 3.25, 'S');
        assertEquals("Latte", item.getName());
    }

    @Test
    void isADrink() {
        assertTrue(new Drink("Latte", 3.25, 'S').isDrink());
    }

    @Test
    void smallCostsThePrice() {
        assertEquals(3.25, new Drink("Latte", 3.25, 'S').getPrice(), 0.001);
    }

    @Test
    void mediumCostsFiftyCentsMore() {
        assertEquals(3.75, new Drink("Latte", 3.25, 'M').getPrice(), 0.001);
    }

    @Test
    void largeCostsOneDollarMore() {
        assertEquals(4.25, new Drink("Latte", 3.25, 'L').getPrice(), 0.001);
    }

    @Test
    void lowerCaseSizeBecomesUpperCase() {
        assertEquals('M', new Drink("Latte", 3.25, 'm').getSize());
        assertEquals('L', new Drink("Latte", 3.25, 'l').getSize());
    }

    @Test
    void anyOtherSizeBecomesSmall() {
        assertEquals('S', new Drink("Latte", 3.25, 'X').getSize());
        assertEquals(3.25, new Drink("Latte", 3.25, 'X').getPrice(), 0.001);
    }

    @Test
    void toStringShowsTheSize() {
        assertEquals("Latte (M) - $3.75", new Drink("Latte", 3.25, 'M').toString());
        assertEquals("Coffee (S) - $2.00", new Drink("Coffee", 2.00, 's').toString());
    }

    @Test
    void upchargesAreConstants() {
        assertEquals(0.50, Drink.MEDIUM_UPCHARGE, 0.001);
        assertEquals(1.00, Drink.LARGE_UPCHARGE, 0.001);
    }
}
class FoodTest {

    @Test
    void isAMenuItemButNotADrink() {
        MenuItem item = new Food("Bagel", 2.75, false);
        assertEquals("Bagel", item.getName());
        assertFalse(item.isDrink());
    }

    @Test
    void remembersIfItIsHeated() {
        assertTrue(new Food("Bagel", 2.75, true).isHeated());
        assertFalse(new Food("Bagel", 2.75, false).isHeated());
    }

    @Test
    void notHeatedCostsThePrice() {
        assertEquals(2.75, new Food("Bagel", 2.75, false).getPrice(), 0.001);
    }

    @Test
    void heatedCostsFiftyCentsMore() {
        assertEquals(3.25, new Food("Bagel", 2.75, true).getPrice(), 0.001);
    }

    @Test
    void toStringSaysHeated() {
        assertEquals("Bagel, heated - $3.25", new Food("Bagel", 2.75, true).toString());
    }

    @Test
    void toStringNotHeatedLooksLikeAMenuItem() {
        assertEquals("Bagel - $2.75", new Food("Bagel", 2.75, false).toString());
    }

    @Test
    void heatFeeIsAConstant() {
        assertEquals(0.50, Food.HEAT_FEE, 0.001);
    }
}

