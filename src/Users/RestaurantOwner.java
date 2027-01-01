package Users;

import restaurent.FoodItem;
import restaurent.Restaurent;

public class RestaurantOwner extends User {

    private Restaurent restaurent;

    public RestaurantOwner(String name, String username, String email, String phone,
                           String password) {
        super(name, username, email, phone, password);
        this.restaurent = null;
    }

    public Restaurent getRestaurent() {
        return restaurent;
    }

    public void setRestaurent(Restaurent restaurent) {
        this.restaurent = restaurent;
        if (restaurent != null && restaurent.getOwner() != this) {
            restaurent.setOwner(this);
        }
    }

    public boolean addFoodItem(FoodItem item) {
        return restaurent != null && restaurent.addFoodItem(item);
    }

    public FoodItem addFoodItem(String name, String description, double price) {
        if (restaurent == null) {
            return null;
        }
        return restaurent.addFoodItem(name, description, price);
    }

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
