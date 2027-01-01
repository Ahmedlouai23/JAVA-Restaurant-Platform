package orders;

import restaurent.FoodItem;

public class OrderItem {

    private final FoodItem foodItem;
    private int quantity;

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

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("The quantity must be at least 1.");
        }
        this.quantity = quantity;
    }

    public void increaseQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }

    public double getSubtotal() {
        return foodItem.getPrice() * quantity;
    }

    public void display() {
        System.out.printf("  - %s x%d : %.2f DZD%n",
                foodItem.getName(), quantity, getSubtotal());
    }

    @Override
    public String toString() {
        return foodItem.getName() + " x" + quantity;
    }
}
