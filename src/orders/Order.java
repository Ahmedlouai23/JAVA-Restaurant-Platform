package orders;

import java.util.ArrayList;

import Users.Customer;
import Users.DeliveryAgent;
import restaurent.FoodItem;
import restaurent.Restaurent;

/**
 * A customer order placed at one restaurant.
 *
 * <p>Associations: an order belongs to a {@link Customer}, comes from a
 * {@link Restaurent}, contains several {@link OrderItem} lines and is
 * delivered by a {@link DeliveryAgent}.</p>
 */
public class Order {

    /** Static member: counts every order created, gives each order its id. */
    private static int totalOrders = 0;

    private final int id;
    private final Customer customer;
    private final Restaurent restaurent;
    private final ArrayList<OrderItem> items;
    private DeliveryAgent deliveryAgent;
    private OrderStatus status;

    /**
     * Creates an empty pending order. Items are then added with
     * {@link #addItem(FoodItem, int)}.
     */
    public Order(Customer customer, Restaurent restaurent) {
        totalOrders++;
        this.id = totalOrders;
        this.customer = customer;
        this.restaurent = restaurent;
        this.items = new ArrayList<>();
        this.deliveryAgent = null;
        this.status = OrderStatus.PENDING;
    }

    /** @return the total number of orders created (static member). */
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

    /** @return a copy of the order lines (the original list stays private). */
    public ArrayList<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }

    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Adds one unit of a food item to the order.
     * One of two overloaded {@code addItem} methods (static polymorphism).
     *
     * @return {@code true} if the item was added
     */
    public boolean addItem(FoodItem item) {
        return addItem(item, 1);
    }

    /**
     * Adds a quantity of a food item to the order. If the item is already
     * in the order, its quantity is increased instead of adding a new line.
     * Overload of {@link #addItem(FoodItem)}.
     *
     * @return {@code true} if the item was added (it must be available)
     */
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

    /** @return the total price of the order, in DZD. */
    public double getTotal() {
        double total = 0;
        for (OrderItem line : items) {
            total += line.getSubtotal();
        }
        return total;
    }

    /**
     * Assigns this order to a delivery agent.
     *
     * @return {@code true} if the assignment was done
     */
    public boolean assignDeliveryAgent(DeliveryAgent agent) {
        if (agent == null || status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }
        this.deliveryAgent = agent;
        agent.addAssignedOrder(this);
        return true;
    }

    /**
     * Moves the order to a new status and keeps the delivery agent's
     * availability consistent: he is busy while out for delivery and
     * becomes available again once the order is delivered or cancelled.
     */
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

    /**
     * Cancels the order, unless it is already out for delivery or delivered.
     *
     * @return {@code true} if the order was cancelled
     */
    public boolean cancel() {
        if (status == OrderStatus.OUT_FOR_DELIVERY
                || status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }
        updateStatus(OrderStatus.CANCELLED);
        return true;
    }

    /** @return {@code true} if the order is finished (delivered or cancelled). */
    public boolean isFinished() {
        return status == OrderStatus.DELIVERED || status == OrderStatus.CANCELLED;
    }

    /** Displays the full order information. */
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
