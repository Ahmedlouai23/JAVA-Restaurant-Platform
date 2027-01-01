package orders;

import restaurent.FoodItem;

/**
 * One line of an order: a food item and the ordered quantity.
 * Association between an {@link Order} and a {@link FoodItem}.
 */
public class OrderItem {

    private final FoodItem foodItem;
    private int quantity;

    /**
     * @param foodItem the ordered food item
     * @param quantity how many times it is ordered (must be at least 1)
     */
    public OrderItem(FoodItem foodItem, int quantity) {
        if (foodItem == null) {
            throw new IllegalArgumentException("The food item cannot be null.");
        }
        this.foodItem = foodItem;
        if (quantity < 1) {
            throw new IllegalArgumentException("The quantity must be at least 1.");
        }
        this.quantity = quantity;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public int getQuantity() {
        return quantity;
    }

    /** Sets the quantity; it must stay at least 1. */
    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("The quantity must be at least 1.");
        }
        this.quantity = quantity;
    }

    /** Increases the quantity by the given amount. */
    public void increaseQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }

    /** @return price of this line: unit price multiplied by quantity. */
    public double getSubtotal() {
        return foodItem.getPrice() * quantity;
    }

    /** Displays this order line. */
    public void display() {
        System.out.printf("  - %s x%d : %.2f DZD%n",
                foodItem.getName(), quantity, getSubtotal());
    }

    @Override
    public String toString() {
        return foodItem.getName() + " x" + quantity;
    }
}
