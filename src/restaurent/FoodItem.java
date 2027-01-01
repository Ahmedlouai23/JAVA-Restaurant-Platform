package restaurent;

public class FoodItem {

    private static int totalFoodItems = 0;

    private final int id;
    private String name;
    private String description;
    private double price;
    private boolean available;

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

    public FoodItem(String name, double price) {
        this(name, "", price);
    }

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

    public void makeAvailable() {
        this.available = true;
    }

    public void makeUnavailable() {
        this.available = false;
    }

    public boolean toggleAvailability() {
        this.available = !this.available;
        return this.available;
    }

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
