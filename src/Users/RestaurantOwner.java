package Users;

import restaurent.FoodItem;
import restaurent.Restaurent;

/**
 * A restaurant owner: manages one restaurant and its menu.
 * Inherits the account data and behaviour from {@link User}.
 */
public class RestaurantOwner extends User {

    /** Association: an owner manages one restaurant. */
    private Restaurent restaurent;

    public RestaurantOwner(String name, String username, String email, String phone,
                           String password) {
        super(name, username, email, phone, password);
        this.restaurent = null;
    }

    public Restaurent getRestaurent() {
        return restaurent;
    }

    /** Links this owner to a restaurant (and the restaurant back to him). */
    public void setRestaurent(Restaurent restaurent) {
        this.restaurent = restaurent;
        if (restaurent != null && restaurent.getOwner() != this) {
            restaurent.setOwner(this);
        }
    }

    /**
     * Adds an existing food item to the restaurant menu.
     * This is one of two overloaded {@code addFoodItem} methods
     * (static polymorphism).
     *
     * @return {@code true} if the item was added
     */
    public boolean addFoodItem(FoodItem item) {
        return restaurent != null && restaurent.addFoodItem(item);
    }

    /**
     * Creates a food item and adds it to the restaurant menu.
     * Overload of {@link #addFoodItem(FoodItem)}.
     *
     * @return the created item, or {@code null} if there is no restaurant
     */
    public FoodItem addFoodItem(String name, String description, double price) {
        if (restaurent == null) {
            return null;
        }
        return restaurent.addFoodItem(name, description, price);
    }

    /** @return {@code true} if an item with this name was removed from the menu */
    public boolean removeFoodItem(String itemName) {
        return restaurent != null && restaurent.removeFoodItem(itemName);
    }

    @Override
    public String getRole() {
        return "Restaurant Owner";
    }

    @Override
    public void interactWithPlatform() {
        if (restaurent != null) {
            System.out.println(getName() + " manages the restaurant \"" + restaurent.getName()
                    + "\" and its menu.");
        } else {
            System.out.println(getName() + " manages a restaurant on the platform.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Restaurant: " + (restaurent == null ? "none" : restaurent.getName()));
    }
}
