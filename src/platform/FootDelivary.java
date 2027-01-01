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

public class FootDelivary {

    private final String name;
    private final ArrayList<User> users;
    private final ArrayList<Restaurent> restaurents;
    private final ArrayList<Order> orders;

    public FootDelivary(String name) {
        this.name = name;
        this.users = new ArrayList<>();
        this.restaurents = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<User> getUsers() {
        return new ArrayList<>(users);
    }

    public ArrayList<Restaurent> getRestaurents() {
        return new ArrayList<>(restaurents);
    }

    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    public boolean registerUser(User user) {
        if (user == null || findUserByUsername(user.getUsername()) != null) {
            return false;
        }
        users.add(user);
        return true;
    }

    public int registerUser(User... newUsers) {
        int registered = 0;
        for (User user : newUsers) {
            if (registerUser(user)) {
                registered++;
            }
        }
        return registered;
    }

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

    public User login(String username, String password) {
        User user = findUserByUsername(username);
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }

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

    public Order createOrder(Customer customer, Restaurent restaurent) {
        Order order = new Order(customer, restaurent);
        orders.add(order);
        customer.addOrder(order);
        return order;
    }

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

    public boolean assignFirstAvailableAgent(Order order) {
        DeliveryAgent agent = findAvailableDeliveryAgent();
        return agent != null && order.assignDeliveryAgent(agent);
    }

    public boolean assignOrder(Order order, DeliveryAgent agent) {
        return order != null && order.assignDeliveryAgent(agent);
    }

    public ArrayList<Order> getOrdersOfCustomer(Customer customer) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomer() == customer) {
                result.add(order);
            }
        }
        return result;
    }

    public ArrayList<Order> getOrdersOfRestaurent(Restaurent restaurent) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getRestaurent() == restaurent) {
                result.add(order);
            }
        }
        return result;
    }

    public ArrayList<Order> getOrdersOfAgent(DeliveryAgent agent) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getDeliveryAgent() == agent) {
                result.add(order);
            }
        }
        return result;
    }

    public void displayUsers() {
        System.out.println("----- Users of " + name + " -----");
        for (User user : users) {
            user.interactWithPlatform();
        }
    }

    public void displayRestaurents() {
        System.out.println("----- Restaurants -----");
        for (int i = 0; i < restaurents.size(); i++) {
            Restaurent restaurent = restaurents.get(i);
            System.out.println((i + 1) + ". " + restaurent.getName()
                    + " - " + restaurent.getAddress()
                    + " (owner: " + restaurent.getOwner().getName() + ")");
        }
    }

    private int countUsers(Class<? extends User> type) {
        int count = 0;
        for (User user : users) {
            if (type.isInstance(user)) {
                count++;
            }
        }
        return count;
    }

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
