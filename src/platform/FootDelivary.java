package platform;

import java.util.ArrayList;

import Users.Customer;
import Users.DeliveryAgent;
import Users.RestaurantOwner;
import Users.User;
import orders.Order;
import orders.OrderStatus;
import restaurent.FoodItem;
import restaurent.Restaurent;

/**
 * The food delivery platform itself.
 *
 * <p>It groups and manages the users, the restaurants and the orders
 * (associations), handles the login, and centralises the operations:
 * creating orders, assigning delivery agents, following order statuses
 * and computing the global statistics.</p>
 *
 * <p>Everything is kept in memory in {@link ArrayList} collections:
 * there is no file storage, so the data is recreated at each start.</p>
 *
 * <p>(The class and package names keep the spelling chosen in the project.)</p>
 */
public class FootDelivary {

    private final String name;
    private final ArrayList<User> users;
    private final ArrayList<Restaurent> restaurents;
    private final ArrayList<Order> orders;

    /** Creates an empty platform with the given name. */
    public FootDelivary(String name) {
        this.name = name;
        this.users = new ArrayList<>();
        this.restaurents = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /** @return a copy of the registered users. */
    public ArrayList<User> getUsers() {
        return new ArrayList<>(users);
    }

    /** @return a copy of the registered restaurants. */
    public ArrayList<Restaurent> getRestaurents() {
        return new ArrayList<>(restaurents);
    }

    /** @return a copy of all the orders managed by the platform. */
    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    // ------------------------------------------------------------------
    // Registration and login
    // ------------------------------------------------------------------

    /**
     * Registers one user. Usernames must be unique.
     * One of two overloaded {@code registerUser} methods (static polymorphism).
     *
     * @return {@code true} if the user was registered
     */
    public boolean registerUser(User user) {
        if (user == null || findUserByUsername(user.getUsername()) != null) {
            return false;
        }
        users.add(user);
        return true;
    }

    /**
     * Registers several users at once.
     * Overload of {@link #registerUser(User)}.
     *
     * @return how many users were actually registered
     */
    public int registerUser(User... newUsers) {
        int registered = 0;
        for (User user : newUsers) {
            if (registerUser(user)) {
                registered++;
            }
        }
        return registered;
    }

    /** @return the user with this username (case-insensitive), or {@code null} */
    public User findUserByUsername(String username) {
        if (username == null) {
            return null;
        }
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return user;
            }
        }
        return null;
    }

    /**
     * Tries to log a user in.
     *
     * @return the logged-in user, or {@code null} if the username does not
     *         exist or the password is wrong
     */
    public User login(String username, String password) {
        User user = findUserByUsername(username);
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }

    /** Adds a restaurant to the platform. */
    public boolean addRestaurent(Restaurent restaurent) {
        if (restaurent == null || restaurents.contains(restaurent)) {
            return false;
        }
        restaurents.add(restaurent);
        if (restaurent.getOwner() != null) {
            restaurent.getOwner().setRestaurent(restaurent);
        }
        return true;
    }

    // ------------------------------------------------------------------
    // Order operations management
    // ------------------------------------------------------------------

    /**
     * Creates an empty order for a customer at a restaurant and registers
     * it in the platform and in the customer's history.
     * Items are then added to the returned order.
     */
    public Order createOrder(Customer customer, Restaurent restaurent) {
        Order order = new Order(customer, restaurent);
        orders.add(order);
        customer.addOrder(order);
        return order;
    }

    /**
     * Places a complete order with a single food item, then assigns the
     * first available delivery agent (if there is one).
     * Overloaded operation built on top of {@link #createOrder}.
     *
     * @return the created order, or {@code null} if the item is unavailable
     */
    public Order placeOrder(Customer customer, Restaurent restaurent,
                            FoodItem item, int quantity) {
        if (item == null || !item.isAvailable() || quantity < 1) {
            return null;
        }
        Order order = createOrder(customer, restaurent);
        order.addItem(item, quantity);
        assignFirstAvailableAgent(order);
        return order;
    }

    /** @return the first available delivery agent, or {@code null} if none */
    public DeliveryAgent findAvailableDeliveryAgent() {
        for (User user : users) {
            if (user instanceof DeliveryAgent) {
                DeliveryAgent agent = (DeliveryAgent) user;
                if (agent.isAvailable()) {
                    return agent;
                }
            }
        }
        return null;
    }

    /**
     * Assigns the first available delivery agent to an order.
     *
     * @return {@code true} if an agent was assigned
     */
    public boolean assignFirstAvailableAgent(Order order) {
        DeliveryAgent agent = findAvailableDeliveryAgent();
        return agent != null && order.assignDeliveryAgent(agent);
    }

    /**
     * Assigns a specific delivery agent to an order.
     *
     * @return {@code true} if the assignment was done
     */
    public boolean assignOrder(Order order, DeliveryAgent agent) {
        return order != null && order.assignDeliveryAgent(agent);
    }

    /** @return the orders placed by one customer. */
    public ArrayList<Order> getOrdersOfCustomer(Customer customer) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomer() == customer) {
                result.add(order);
            }
        }
        return result;
    }

    /** @return the orders received by one restaurant. */
    public ArrayList<Order> getOrdersOfRestaurent(Restaurent restaurent) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getRestaurent() == restaurent) {
                result.add(order);
            }
        }
        return result;
    }

    /** @return the orders assigned to one delivery agent. */
    public ArrayList<Order> getOrdersOfAgent(DeliveryAgent agent) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getDeliveryAgent() == agent) {
                result.add(order);
            }
        }
        return result;
    }

    // ------------------------------------------------------------------
    // Display and global statistics
    // ------------------------------------------------------------------

    /** Displays every user through a {@code User} reference (polymorphism). */
    public void displayUsers() {
        System.out.println("----- Users of " + name + " -----");
        for (User user : users) {
            user.interactWithPlatform();
        }
    }

    /** Displays the list of restaurants. */
    public void displayRestaurents() {
        System.out.println("----- Restaurants -----");
        for (int i = 0; i < restaurents.size(); i++) {
            Restaurent restaurent = restaurents.get(i);
            System.out.println((i + 1) + ". " + restaurent.getName()
                    + " - " + restaurent.getAddress()
                    + " (owner: " + restaurent.getOwner().getName() + ")");
        }
    }

    /** Counts how many registered users have the given class. */
    private int countUsers(Class<? extends User> type) {
        int count = 0;
        for (User user : users) {
            if (type.isInstance(user)) {
                count++;
            }
        }
        return count;
    }

    /** Displays the global statistics of the platform (static members). */
    public void displayStatistics() {
        int delivered = 0;
        int cancelled = 0;
        double revenue = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.DELIVERED) {
                delivered++;
                revenue += order.getTotal();
            } else if (order.getStatus() == OrderStatus.CANCELLED) {
                cancelled++;
            }
        }

        System.out.println("----- Statistics of " + name + " -----");
        System.out.println("Total users        : " + User.getTotalUsers()
                + " (" + countUsers(Customer.class) + " customers, "
                + countUsers(RestaurantOwner.class) + " restaurant owners, "
                + countUsers(DeliveryAgent.class) + " delivery agents)");
        System.out.println("Total restaurants  : " + Restaurent.getTotalRestaurents());
        System.out.println("Total food items   : " + FoodItem.getTotalFoodItems());
        System.out.println("Total orders       : " + Order.getTotalOrders()
                + " (" + delivered + " delivered, " + cancelled + " cancelled)");
        System.out.printf("Delivered revenue  : %.2f DZD%n", revenue);
    }
}
