package orders;

import java.util.ArrayList;

import Users.Customer;
import Users.DeliveryAgent;
import restaurent.FoodItem;
import restaurent.Restaurent;

public class Order {

    private static int totalOrders = 0;

    private final int id;
    private final Customer customer;
    private final Restaurent restaurent;
    private final ArrayList<OrderItem> items;
    private DeliveryAgent deliveryAgent;
    private OrderStatus status;

    public Order(Customer customer, Restaurent restaurent) {
        totalOrders++;
        this.id = totalOrders;
        this.customer = customer;
        this.restaurent = restaurent;
        this.items = new ArrayList<>();
        this.deliveryAgent = null;
        this.status = OrderStatus.PENDING;
    }

    public static int getTotalOrders() {
        return totalOrders;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Restaurent getRestaurent() {
        return restaurent;
    }

    public ArrayList<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public boolean addItem(FoodItem item) {
        return addItem(item, 1);
    }

    public boolean addItem(FoodItem item, int quantity) {
        if (item == null || quantity < 1 || !item.isAvailable()) {
            return false;
        }
        for (OrderItem line : items) {
            if (line.getFoodItem() == item) {
                line.increaseQuantity(quantity);
                return true;
            }
        }
        items.add(new OrderItem(item, quantity));
        return true;
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem line : items) {
            total += line.getSubtotal();
        }
        return total;
    }

    public boolean assignDeliveryAgent(DeliveryAgent agent) {
        if (agent == null || status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }
        this.deliveryAgent = agent;
        agent.addAssignedOrder(this);
        return true;
    }

    public void updateStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            return;
        }
        this.status = newStatus;
        if (deliveryAgent != null) {
            if (newStatus == OrderStatus.OUT_FOR_DELIVERY) {
                deliveryAgent.setAvailable(false);
            } else if (newStatus == OrderStatus.DELIVERED
                    || newStatus == OrderStatus.CANCELLED) {
                deliveryAgent.setAvailable(true);
            }
        }
    }

    public boolean cancel() {
        if (status == OrderStatus.OUT_FOR_DELIVERY
                || status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }
        updateStatus(OrderStatus.CANCELLED);
        return true;
    }

    public boolean isFinished() {
        return status == OrderStatus.DELIVERED || status == OrderStatus.CANCELLED;
    }

    public void displayInfo() {
        System.out.println("Order #" + id + " - " + status);
        System.out.println("  Customer  : " + customer.getName()
                + " (" + customer.getAddress() + ")");
        System.out.println("  Restaurant: " + restaurent.getName());
        System.out.println("  Items:");
        if (items.isEmpty()) {
            System.out.println("    (no items)");
        }
        for (OrderItem line : items) {
            line.display();
        }
        System.out.printf("  Total     : %.2f DZD%n", getTotal());
        System.out.println("  Delivery  : "
                + (deliveryAgent == null ? "not assigned yet" : deliveryAgent.getName()));
    }

    @Override
    public String toString() {
        return "Order #" + id + " (" + status + ", "
                + String.format("%.2f DZD", getTotal()) + ")";
    }
}
