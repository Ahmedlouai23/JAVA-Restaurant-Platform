package orders;

/**
 * The possible states of an order, from creation to delivery.
 * The normal flow is:
 * PENDING -&gt; PREPARING -&gt; READY -&gt; OUT_FOR_DELIVERY -&gt; DELIVERED.
 * An order can also be CANCELLED before it goes out for delivery.
 */
public enum OrderStatus {
    PENDING("Pending"),
    PREPARING("Preparing"),
    READY("Ready"),
    OUT_FOR_DELIVERY("Out for delivery"),
    DELIVERED("Delivered"),
    CANCELLED("Cancelled");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    /** @return a readable label, for example {@code "Out for delivery"}. */
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
