package restaurent;

import java.util.ArrayList;

import Users.RestaurantOwner;

public class Restaurent {

    private static int totalRestaurents = 0;

    private final int id;
    private String name;
    private String address;

    private RestaurantOwner owner;

    private final ArrayList<FoodItem> menu;

    public Restaurent(String name, String address, RestaurantOwner owner) {
        totalRestaurents++;
        this.id = totalRestaurents;
        this.name = name;
        this.address = address;
        this.menu = new ArrayList<>();
        this.owner = owner;

    }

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

    public ArrayList<FoodItem> getMenu() {
        return new ArrayList<>(menu);
    }

    public ArrayList<FoodItem> getAvailableMenu() {
        ArrayList<FoodItem> available = new ArrayList<>();
        for (FoodItem item : menu) {
            if (item.isAvailable()) {
                available.add(item);
            }
        }
        return available;
    }

    public boolean addFoodItem(FoodItem item) {
        if (item == null || menu.contains(item)) {
            return false;
        }
        menu.add(item);
        return true;
    }

    public FoodItem addFoodItem(String name, String description, double price) {
        FoodItem item = new FoodItem(name, description, price);
        menu.add(item);
        return item;
    }

    public boolean removeFoodItem(String itemName) {
        FoodItem item = findFoodItem(itemName);
        if (item == null) {
            return false;
        }
        menu.remove(item);
        return true;
    }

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

    public void displayInfo() {
        System.out.println("Restaurant: " + name);
        System.out.println("Address   : " + address);
        System.out.println("Owner     : " + (owner == null ? "none" : owner.getName()));
        System.out.println("Menu items: " + menu.size()
                + " (" + getAvailableMenu().size() + " available)");
    }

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
