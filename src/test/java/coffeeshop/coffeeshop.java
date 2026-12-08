package coffeeshop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Duration;
import java.util.Scanner;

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
class MenuTest {

    @Test
    void hasEightItems() {
        assertEquals(8, new Menu().size());
    }

    @Test
    void itemOneIsSmallCoffee() {
        MenuItem item = new Menu().getItem(1);
        assertEquals("Coffee", item.getName());
        assertEquals(2.00, item.getPrice(), 0.001);
        assertTrue(item.isDrink());
    }

    @Test
    void itemsAreInTheOrderFromTheTable() {
        Menu menu = new Menu();
        String[] names = {"Coffee", "Latte", "Cappuccino", "Hot Chocolate", "Iced Tea",
                "Bagel", "Blueberry Muffin", "Breakfast Sandwich"};
        double[] prices = {2.00, 3.25, 3.25, 2.50, 2.25, 2.75, 2.50, 4.50};
        for (int i = 0; i < names.length; i++) {
            assertEquals(names[i], menu.getItem(i + 1).getName(), "item " + (i + 1));
            assertEquals(prices[i], menu.getItem(i + 1).getPrice(), 0.001, "item " + (i + 1));
        }
    }

    @Test
    void drinksAreOneToFiveFoodIsSixToEight() {
        Menu menu = new Menu();
        for (int n = 1; n <= 5; n++) {
            assertTrue(menu.getItem(n).isDrink(), "item " + n + " should be a drink");
        }
        for (int n = 6; n <= 8; n++) {
            assertFalse(menu.getItem(n).isDrink(), "item " + n + " should be food");
        }
    }

    @Test
    void numbersOutsideTheMenuGiveNull() {
        Menu menu = new Menu();
        assertNull(menu.getItem(0));
        assertNull(menu.getItem(9));
        assertNull(menu.getItem(-3));
    }

    @Test
    void toStringNumbersEveryLine() {
        String text = new Menu().toString();
        assertTrue(text.contains("1. Coffee (S) - $2.00"), text);
        assertTrue(text.contains("6. Bagel - $2.75"), text);
        assertTrue(text.contains("8. Breakfast Sandwich - $4.50"), text);
    }
}
class OrderTest {

    private Order latteAndBagel() {
        Order order = new Order();
        order.addItem(new Drink("Latte", 3.25, 'M'));    // 3.75
        order.addItem(new Food("Bagel", 2.75, true));    // 3.25
        return order;
    }

    @Test
    void newOrderIsEmpty() {
        Order order = new Order();
        assertTrue(order.isEmpty());
        assertEquals(0, order.getItemCount());
        assertEquals(0.0, order.getSubtotal(), 0.001);
    }

    @Test
    void eachNewOrderGetsTheNextNumber() {
        Order first = new Order();
        Order second = new Order();
        assertEquals(first.getOrderNumber() + 1, second.getOrderNumber());
    }

    @Test
    void addItemCountsItems() {
        Order order = latteAndBagel();
        assertEquals(2, order.getItemCount());
        assertFalse(order.isEmpty());
    }}

class CoffeeShopTest {

    private Order latteAndBagel() {
        Order order = new Order();
        order.addItem(new Drink("Latte", 3.25, 'M'));    // 3.75
        order.addItem(new Food("Bagel", 2.75, true));    // 3.25
        return order;
    }

    @Test
    void keepsItsNameAndHasAMenu() {
        CoffeeShop shop = new CoffeeShop("Hornet Coffee");
        assertEquals("Hornet Coffee", shop.getName());
        assertEquals(8, shop.getMenu().size());
    }

    @Test
    void newShopHasNoSales() {
        CoffeeShop shop = new CoffeeShop("Hornet Coffee");
        assertEquals(0, shop.getOrdersCompleted());
        assertEquals(0, shop.getItemsSold());
        assertEquals(0.0, shop.getTotalSales(), 0.001);
    }

    @Test
    void checkoutGivesBackTheTotal() {
        CoffeeShop shop = new CoffeeShop("Hornet Coffee");
        assertEquals(8.40, shop.checkout(latteAndBagel(), 20), 0.001);
    }

    @Test
    void checkoutAddsUpSales() {
        CoffeeShop shop = new CoffeeShop("Hornet Coffee");
        shop.checkout(latteAndBagel(), 0);     // 7.00
        shop.checkout(latteAndBagel(), 20);    // 8.40
        assertEquals(2, shop.getOrdersCompleted());
        assertEquals(4, shop.getItemsSold());
        assertEquals(15.40, shop.getTotalSales(), 0.001);
    }

    @Test
    void emptyOrderIsNotRecorded() {
        CoffeeShop shop = new CoffeeShop("Hornet Coffee");
        assertEquals(0.0, shop.checkout(new Order(), 20), 0.001);
        assertEquals(0, shop.getOrdersCompleted());
    }

    @Test
    void salesReportShowsTheNumbers() {
        CoffeeShop shop = new CoffeeShop("Hornet Coffee");
        shop.checkout(latteAndBagel(), 20);
        String report = shop.salesReport();
        assertTrue(report.contains("Hornet Coffee"), report);
        assertTrue(report.contains("Orders: 1"), report);
        assertTrue(report.contains("Items sold: 2"), report);
        assertTrue(report.contains("Total: $8.40"), report);
    }
}
class CoffeeShopAppTest {

    private final PrintStream realOut = System.out;
    private final ByteArrayOutputStream printed = new ByteArrayOutputStream();

    @BeforeEach
    void catchOutput() {
        System.setOut(new PrintStream(printed));
    }

    @AfterEach
    void putOutputBack() {
        System.setOut(realOut);
    }

    private String play(String keys) {
        assertTimeoutPreemptively(Duration.ofSeconds(3), () -> {
            new CoffeeShopApp(new Scanner(keys)).run();
        }, "The app did not stop. Does picking 0 end the loop?");
        return printed.toString();
    }

    private int count(String text, String part) {
        int count = 0;
        int at = text.indexOf(part);
        while (at != -1) {
            count++;
            at = text.indexOf(part, at + 1);
        }
        return count;
    }

    @Test
    void zeroClosesTheShop() {
        String out = play("0\n");
        assertTrue(out.contains("HORNET COFFEE"), out);
        assertTrue(out.contains("Shop closed. Goodbye!"), out);
    }

    @Test
    void theMenuComesBackAfterEveryChoice() {
        String out = play("1\n4\n7\n0\n");
        assertEquals(4, count(out, "0. Close the shop"), out);
        assertEquals(1, count(out, "Shop closed. Goodbye!"), out);
    }

    @Test
    void aWrongNumberDoesNotEndTheGame() {
        String out = play("9\n0\n");
        assertTrue(out.contains("That is not on the list. Pick 0 to 7."), out);
        assertTrue(out.contains("Shop closed. Goodbye!"), out);
    }

    @Test
    void lettersDoNotCrashTheGame() {
        String out = play("abc\n0\n");
        assertTrue(out.contains("Please type a number"), out);
        assertTrue(out.contains("Shop closed. Goodbye!"), out);
    }

    @Test
    void seeTheMenu() {
        String out = play("1\n0\n");
        assertTrue(out.contains("1. Coffee (S) - $2.00"), out);
        assertTrue(out.contains("8. Breakfast Sandwich - $4.50"), out);
    }

    @Test
    void addALargeCoffee() {
        String out = play("2\n1\nL\n4\n0\n");
        assertTrue(out.contains("Coffee (L) - $3.00"), out);
    }

    @Test
    void addAHeatedBagel() {
        String out = play("2\n6\ny\n4\n0\n");
        assertTrue(out.contains("Bagel, heated - $3.25"), out);
    }

    @Test
    void removeAnItem() {
        String out = play("2\n1\nS\n3\n1\n4\n0\n");
        assertTrue(out.contains("Your order is empty."), out);
    }

    @Test
    void checkoutWithCouponAndTip() {
        // Latte (M) 3.75 + heated Bagel 3.25 = 7.00, coupon -0.70, 20% tip 1.26 = 7.56
        String keys = "2\n2\nM\n" + "2\n6\ny\n" + "5\nhornet10\n" + "6\n20\n" + "7\n" + "0\n";
        String out = play(keys);
        assertTrue(out.contains("$7.56"), out);
        assertTrue(out.contains("Orders: 1"), out);
        assertTrue(out.contains("Items sold: 2"), out);
    }

    @Test
    void checkoutStartsANewOrder() {
        String out = play("2\n1\nS\n6\n0\n4\n0\n");
        assertTrue(out.contains("Your order is empty."), out);
    }
}

