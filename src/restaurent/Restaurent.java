package restaurent;

import java.util.ArrayList;

import Users.RestaurantOwner;

/**
 * A restaurant registered on the platform, with its menu of food items.
 * (The class and package names keep the spelling chosen in the project.)
 */
public class Restaurent {

    /** Static member: counts every restaurant created. */
    private static int totalRestaurents = 0;

    private final int id;
    private String name;
    private String address;

    /** Association: the owner who manages this restaurant. */
    private RestaurantOwner owner;

    /** Association: the menu, a collection of food items. */
    private final ArrayList<FoodItem> menu;

    /**
     * Creates a restaurant and links it to its owner.
     *
     * @param name    name of the restaurant
     * @param address address of the restaurant
     * @param owner   the restaurant owner (may be {@code null} at first)
     */
    public Restaurent(String name, String address, RestaurantOwner owner) {
        totalRestaurents++;
        this.id = totalRestaurents;
        this.name = name;
        this.address = address;
        this.menu = new ArrayList<>();
        this.owner = owner;
        // The link back from the owner to this restaurant is completed
        // when the restaurant is registered on the platform.
    }

    /** @return the total number of restaurants created (static member). */
    public static int getTotalRestaurents() {
        return totalRestaurents;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address.trim();
        }
    }

    public RestaurantOwner getOwner() {
        return owner;
    }

    public void setOwner(RestaurantOwner owner) {
        this.owner = owner;
    }

    /** @return a copy of the full menu (the original list stays private). */
    public ArrayList<FoodItem> getMenu() {
        return new ArrayList<>(menu);
    }

    /** @return only the food items that can currently be ordered. */
    public ArrayList<FoodItem> getAvailableMenu() {
        ArrayList<FoodItem> available = new ArrayList<>();
        for (FoodItem item : menu) {
            if (item.isAvailable()) {
                available.add(item);
            }
        }
        return available;
    }

    /**
     * Adds an existing food item to the menu.
     * One of two overloaded {@code addFoodItem} methods (static polymorphism).
     *
     * @return {@code true} if the item was added
     */
    public boolean addFoodItem(FoodItem item) {
        if (item == null || menu.contains(item)) {
            return false;
        }
        menu.add(item);
        return true;
    }

    /**
     * Creates a food item and adds it to the menu.
     * Overload of {@link #addFoodItem(FoodItem)}.
     *
     * @return the created food item
     */
    public FoodItem addFoodItem(String name, String description, double price) {
        FoodItem item = new FoodItem(name, description, price);
        menu.add(item);
        return item;
    }

    /**
     * Removes a food item from the menu by its name (case-insensitive).
     *
     * @return {@code true} if an item was removed
     */
    public boolean removeFoodItem(String itemName) {
        FoodItem item = findFoodItem(itemName);
        if (item == null) {
            return false;
        }
        menu.remove(item);
        return true;
    }

    /** @return the food item with this name, or {@code null} if not found */
    public FoodItem findFoodItem(String itemName) {
        if (itemName == null) {
            return null;
        }
        for (FoodItem item : menu) {
            if (item.getName().equalsIgnoreCase(itemName.trim())) {
                return item;
            }
        }
        return null;
    }

    /** Displays the restaurant information. */
    public void displayInfo() {
        System.out.println("Restaurant: " + name);
        System.out.println("Address   : " + address);
        System.out.println("Owner     : " + (owner == null ? "none" : owner.getName()));
        System.out.println("Menu items: " + menu.size()
                + " (" + getAvailableMenu().size() + " available)");
    }

    /** Displays the numbered menu, marking unavailable items. */
    public void displayMenu() {
        System.out.println("----- Menu of " + name + " -----");
        if (menu.isEmpty()) {
            System.out.println("(empty menu)");
            return;
        }
        for (int i = 0; i < menu.size(); i++) {
            FoodItem item = menu.get(i);
            System.out.printf("%d. %s - %s | %.2f DZD%s%n", i + 1,
                    item.getName(), item.getDescription(), item.getPrice(),
                    item.isAvailable() ? "" : " [Unavailable]");
        }
    }

    @Override
    public String toString() {
        return name + " (" + address + ")";
    }
}
