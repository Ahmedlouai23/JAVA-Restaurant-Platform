package Users;

import java.util.ArrayList;

import orders.Order;

public class DeliveryAgent extends User {

    private String vehicle;
    private boolean available;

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

    public ArrayList<Order> getAssignedOrders() {
        return new ArrayList<>(assignedOrders);
    }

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
