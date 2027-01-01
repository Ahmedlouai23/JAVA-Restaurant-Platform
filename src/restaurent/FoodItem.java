package restaurent;

/**
 * A food product offered by a restaurant (pizza, burger, dessert, ...).
 * An item can be made available or unavailable on the menu.
 */
public class FoodItem {

    /** Static member: counts every food item created. */
    private static int totalFoodItems = 0;

    private final int id;
    private String name;
    private String description;
    private double price;
    private boolean available;

    /**
     * Creates an available food item.
     *
     * @param name        name of the dish
     * @param description short description of the dish
     * @param price       price in Algerian dinars (DZD), must be positive
     */
    public FoodItem(String name, String description, double price) {
        totalFoodItems++;
        this.id = totalFoodItems;
        this.name = name;
        this.description = description;
        if (price < 0) {
            throw new IllegalArgumentException("The price cannot be negative.");
        }
        this.price = price;
        this.available = true;
    }

    /**
     * Shorter constructor without a description.
     * Constructor overloading is a form of static polymorphism.
     */
    public FoodItem(String name, double price) {
        this(name, "", price);
    }

    /** @return the total number of food items created (static member). */
    public static int getTotalFoodItems() {
        return totalFoodItems;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? "" : description;
    }

    public double getPrice() {
        return price;
    }

    /** Sets the price; a negative price is rejected. */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("The price cannot be negative.");
        }
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /** Puts the item back on the available menu. */
    public void makeAvailable() {
        this.available = true;
    }

    /** Removes the item from the available menu (without deleting it). */
    public void makeUnavailable() {
        this.available = false;
    }

    /** Switches the availability and returns the new state. */
    public boolean toggleAvailability() {
        this.available = !this.available;
        return this.available;
    }

    /** Displays the details of this food item. */
    public void displayDetails() {
        System.out.println(name + " - " + description);
        System.out.printf("  Price: %.2f DZD | %s%n", price,
                available ? "Available" : "Unavailable");
    }

    @Override
    public String toString() {
        return String.format("%s (%.2f DZD)%s", name, price,
                available ? "" : " [Unavailable]");
    }
}
