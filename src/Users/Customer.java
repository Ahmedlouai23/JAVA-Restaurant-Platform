package Users;

import java.util.ArrayList;

import orders.Order;

/**
 * A customer: browses restaurants and places orders.
 * Inherits the account data and behaviour from {@link User}.
 */
public class Customer extends User {

    private String address;

    /** Association: a customer keeps the history of his orders. */
    private final ArrayList<Order> orders;

    public Customer(String name, String username, String email, String phone,
                    String password, String address) {
        super(name, username, email, phone, password);
        this.address = address;
        this.orders = new ArrayList<>();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address.trim();
        }
    }

    /** @return a copy of the customer's orders (the original list stays private). */
    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    /** Adds an order to the customer's history. Called by the platform. */
    public void addOrder(Order order) {
        if (order != null && !orders.contains(order)) {
            orders.add(order);
        }
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public void interactWithPlatform() {
        System.out.println(getName() + " browses the restaurants and orders food.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Address  : " + address);
        System.out.println("Orders   : " + orders.size());
    }
}
