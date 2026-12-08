package coffeeshop;

// STEP 2 · Food: a MenuItem that can be heated up for 50 cents.
//
// Open UML.md and find "Step 2 · Food extends MenuItem".
// First change the class line below to:   public class Food extends MenuItem {
//
//   1 constant:      HEAT_FEE   (public static final double)
//   1 private field: heated
//   1 constructor:   Food(String name, double price, boolean heated). Its first line is super(name, price);
//   3 methods:       isHeated(), and the overrides getPrice(), toString()
//
// Then drag check/coffeeshop/FoodTest.java into src/test/java/coffeeshop/ and run it.
// Commit message (after Drink is green too):  step 2: Drink and Food

public class Food extends MenuItem {
    public static final double HEAT_FEE = 0.50;
    private boolean isHeated;

    public Food(String name, double price, boolean isHeated) {
        super(name, price);
        this.isHeated = isHeated;
    }

    public boolean isHeated() { return isHeated; }

    @Override
    public double getPrice() {
        if (isHeated) {
            return super.getPrice() + HEAT_FEE;
        }
        return super.getPrice();
    }

    @Override
    public String toString(){
        if (isHeated) {
            return super.getName() + ", heated - $" + String.format("%.2f", getPrice());
        }
        return super.toString();
    }


}
