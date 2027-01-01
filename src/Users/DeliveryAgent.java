package Users;

import java.util.ArrayList;

import orders.Order;

/**
 * A delivery agent: delivers customer orders.
 * Inherits the account data and behaviour from {@link User}.
 */
public class DeliveryAgent extends User {

    private String vehicle;
    private boolean available;

    /** Association: the orders assigned to this agent. */
    private final ArrayList<Order> assignedOrders;

    public DeliveryAgent(String name, String username, String email, String phone,
                         String password, String vehicle) {
        super(name, username, email, phone, password);
        this.vehicle = vehicle;
        this.available = true;
        this.assignedOrders = new ArrayList<>();
    }

    public String getVehicle() {
        return vehicle;
    }

    public void setVehicle(String vehicle) {
        if (vehicle != null && !vehicle.trim().isEmpty()) {
            this.vehicle = vehicle.trim();
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /** @return a copy of the assigned orders (the original list stays private). */
    public ArrayList<Order> getAssignedOrders() {
        return new ArrayList<>(assignedOrders);
    }

    /** Assigns an order to this agent. Called by the platform / the order. */
    public void addAssignedOrder(Order order) {
        if (order != null && !assignedOrders.contains(order)) {
            assignedOrders.add(order);
        }
    }

    @Override
    public String getRole() {
        return "Delivery Agent";
    }

    @Override
    public void interactWithPlatform() {
        System.out.println(getName() + " delivers orders to customers by " + vehicle + ".");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Vehicle  : " + vehicle);
        System.out.println("Available: " + (available ? "yes" : "no"));
        System.out.println("Assigned orders: " + assignedOrders.size());
    }
}
