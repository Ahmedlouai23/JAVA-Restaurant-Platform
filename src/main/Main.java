package main;

import java.util.ArrayList;
import java.util.Scanner;

import Users.Customer;
import Users.DeliveryAgent;
import Users.RestaurantOwner;
import Users.User;
import orders.Order;
import orders.OrderItem;
import orders.OrderStatus;
import platform.FootDelivary;
import restaurent.FoodItem;
import restaurent.Restaurent;

/**
 * Entry point of the Food Delivery Application.
 *
 * <p>Execution scenario:</p>
 * <ol>
 *   <li>creation of the food delivery platform;</li>
 *   <li>creation of the users: 2 customers, 2 restaurant owners and
 *       2 delivery agents;</li>
 *   <li>creation of 2 restaurants offering different food items;</li>
 *   <li>interaction between the users and the platform, shown through
 *       {@code User} references (dynamic polymorphism);</li>
 *   <li>creation of 2 customer orders containing different food items;</li>
 *   <li>assignment of the orders to delivery agents;</li>
 *   <li>login, then operations management menus according to the role
 *       (customer / restaurant owner / delivery agent), with the order
 *       information and the global statistics.</li>
 * </ol>
 *
 * <p>There is no file storage: all the data lives in memory and is
 * recreated every time the program starts.</p>
 */
public class Main {

    /** Utility class: it is never instantiated. */
    private Main() {
    }

    public static void main(String[] args) {
        FootDelivary platform = new FootDelivary("Food Delivery Platform");
        seedData(platform);

        Scanner scanner = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("   Welcome to the " + platform.getName());
        System.out.println("==============================================");
        platform.displayUsers();
        System.out.println();
        platform.displayRestaurents();
        System.out.println();
        platform.displayStatistics();

        // Login loop: after logging out, another user can log in.
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("----- Login (type 0 as username to exit) -----");
            String username = readLine(scanner, "Username: ");
            if (username.equals("0") || username.isEmpty()) {
                running = false;
                break;
            }
            String password = readLine(scanner, "Password: ");

            User user = platform.login(username, password);
            if (user == null) {
                System.out.println("Login failed: wrong username or password.");
                continue;
            }

            System.out.println();
            System.out.println("Welcome " + user.getName() + " (" + user.getRole() + ")!");
            user.interactWithPlatform();

            // The menu depends on the real type of the logged-in user.
            if (user instanceof Customer) {
                customerMenu(scanner, platform, (Customer) user);
            } else if (user instanceof RestaurantOwner) {
                ownerMenu(scanner, platform, (RestaurantOwner) user);
            } else if (user instanceof DeliveryAgent) {
                agentMenu(scanner, platform, (DeliveryAgent) user);
            }
            System.out.println("Logged out. See you soon, " + user.getName() + "!");
        }

        System.out.println();
        platform.displayStatistics();
        System.out.println("Goodbye!");
        scanner.close();
    }

    // ------------------------------------------------------------------
    // Demo data: 2 users of each type, 2 restaurants, 2 orders
    // ------------------------------------------------------------------

    private static void seedData(FootDelivary platform) {
        // 2 customers (buyers)
        Customer amine = new Customer("Amine Benali", "amine", "amine@example.com",
                "0550 11 22 33", "amine123", "12 Rue Didouche Mourad, Algiers");
        Customer sara = new Customer("Sara Mansouri", "sara", "sara@example.com",
                "0661 44 55 66", "sara123", "Cite 200 Logements, Bab Ezzouar");

        // 2 restaurant owners
        RestaurantOwner yacine = new RestaurantOwner("Yacine Haddad", "yacine",
                "yacine@example.com", "0770 77 88 99", "yacine123");
        RestaurantOwner lina = new RestaurantOwner("Lina Cherif", "lina",
                "lina@example.com", "0799 10 20 30", "lina123");

        // 2 delivery agents
        DeliveryAgent karim = new DeliveryAgent("Karim Boudiaf", "karim",
                "karim@example.com", "0555 12 34 56", "karim123", "Motorbike");
        DeliveryAgent nadia = new DeliveryAgent("Nadia Saidi", "nadia",
                "nadia@example.com", "0666 65 43 21", "nadia123", "Car");

        // All the users are registered through User references.
        platform.registerUser(amine, sara, yacine, lina, karim, nadia);

        // Restaurant 1, managed by Yacine
        Restaurent pizzaPalace = new Restaurent("Pizza Palace",
                "Algiers Centre", yacine);
        pizzaPalace.addFoodItem("Margherita Pizza", "Tomato, mozzarella, basil", 800);
        pizzaPalace.addFoodItem("Pepperoni Pizza", "Tomato, mozzarella, pepperoni", 1200);
        pizzaPalace.addFoodItem("Tiramisu", "Italian coffee dessert", 400);
        FoodItem seasonalSoup = pizzaPalace.addFoodItem("Seasonal Soup",
                "Soup of the day", 300);
        seasonalSoup.makeUnavailable();

        // Restaurant 2, managed by Lina
        Restaurent burgerHouse = new Restaurent("Burger House",
                "Bab Ezzouar", lina);
        burgerHouse.addFoodItem("Classic Burger", "Beef, lettuce, tomato", 650);
        burgerHouse.addFoodItem("Cheese Burger", "Beef, cheddar, house sauce", 750);
        burgerHouse.addFoodItem("French Fries", "Crispy golden fries", 250);
        FoodItem milkshake = burgerHouse.addFoodItem("Milkshake",
                "Vanilla milkshake", 350);
        milkshake.makeUnavailable();

        platform.addRestaurent(pizzaPalace);
        platform.addRestaurent(burgerHouse);

        // Order 1: Amine orders from Pizza Palace, Karim delivers it.
        Order order1 = platform.createOrder(amine, pizzaPalace);
        order1.addItem(pizzaPalace.findFoodItem("Margherita Pizza"));
        order1.addItem(pizzaPalace.findFoodItem("Tiramisu"), 2);
        platform.assignOrder(order1, karim);
        order1.updateStatus(OrderStatus.PREPARING);

        // Order 2: Sara orders from Burger House, Nadia delivers it.
        Order order2 = platform.createOrder(sara, burgerHouse);
        order2.addItem(burgerHouse.findFoodItem("Cheese Burger"), 2);
        order2.addItem(burgerHouse.findFoodItem("French Fries"));
        platform.assignOrder(order2, nadia);
        order2.updateStatus(OrderStatus.READY);
    }

    // ------------------------------------------------------------------
    // Customer operations
    // ------------------------------------------------------------------

    private static void customerMenu(Scanner scanner, FootDelivary platform,
                                     Customer customer) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println();
            System.out.println("----- Customer menu: " + customer.getName() + " -----");
            System.out.println("1. Display my information");
            System.out.println("2. Browse restaurants");
            System.out.println("3. View a restaurant menu");
            System.out.println("4. Place a new order");
            System.out.println("5. My orders");
            System.out.println("6. Cancel an order");
            System.out.println("7. Platform statistics");
            System.out.println("0. Logout");
            int choice = readInt(scanner, "Your choice: ");

            switch (choice) {
                case 1:
                    customer.displayInfo();
                    break;
                case 2:
                    platform.displayRestaurents();
                    break;
                case 3: {
                    Restaurent restaurent = chooseRestaurent(scanner, platform);
                    if (restaurent != null) {
                        restaurent.displayMenu();
                    }
                    break;
                }
                case 4:
                    placeOrder(scanner, platform, customer);
                    break;
                case 5:
                    displayOrders(platform.getOrdersOfCustomer(customer),
                            "You have no orders yet.");
                    break;
                case 6:
                    cancelOrder(scanner, platform.getOrdersOfCustomer(customer));
                    break;
                case 7:
                    platform.displayStatistics();
                    break;
                case 0:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    /** Lets a customer build an order item by item, then validates it. */
    private static void placeOrder(Scanner scanner, FootDelivary platform,
                                   Customer customer) {
        Restaurent restaurent = chooseRestaurent(scanner, platform);
        if (restaurent == null) {
            return;
        }
        ArrayList<FoodItem> menu = restaurent.getMenu();
        ArrayList<OrderItem> chosen = new ArrayList<>();

        boolean choosing = true;
        while (choosing) {
            restaurent.displayMenu();
            int itemNumber = readInt(scanner,
                    "Item number to add (0 to finish the order): ");
            if (itemNumber == 0) {
                choosing = false;
            } else if (itemNumber < 1 || itemNumber > menu.size()) {
                System.out.println("Invalid item number.");
            } else {
                FoodItem item = menu.get(itemNumber - 1);
                if (!item.isAvailable()) {
                    System.out.println(item.getName() + " is unavailable.");
                } else {
                    int quantity = readInt(scanner, "Quantity: ");
                    if (quantity < 1) {
                        System.out.println("The quantity must be at least 1.");
                    } else {
                        addChosenItem(chosen, item, quantity);
                        System.out.println("Added: " + item.getName() + " x" + quantity);
                    }
                }
            }
        }

        if (chosen.isEmpty()) {
            System.out.println("Order cancelled: no item was chosen.");
            return;
        }

        Order order = platform.createOrder(customer, restaurent);
        for (OrderItem line : chosen) {
            order.addItem(line.getFoodItem(), line.getQuantity());
        }
        if (platform.assignFirstAvailableAgent(order)) {
            System.out.println("Delivery agent assigned: "
                    + order.getDeliveryAgent().getName());
        } else {
            System.out.println("No delivery agent is available right now; "
                    + "the order stays pending assignment.");
        }
        System.out.println("Order placed successfully:");
        order.displayInfo();
    }

    /** Merges a chosen item into the temporary list (same item = more quantity). */
    private static void addChosenItem(ArrayList<OrderItem> chosen,
                                      FoodItem item, int quantity) {
        for (OrderItem line : chosen) {
            if (line.getFoodItem() == item) {
                line.increaseQuantity(quantity);
                return;
            }
        }
        chosen.add(new OrderItem(item, quantity));
    }

    /** Lets a customer cancel one of his orders that is not out yet. */
    private static void cancelOrder(Scanner scanner, ArrayList<Order> orders) {
        ArrayList<Order> cancellable = new ArrayList<>();
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.PENDING
                    || order.getStatus() == OrderStatus.PREPARING) {
                cancellable.add(order);
            }
        }
        if (cancellable.isEmpty()) {
            System.out.println("You have no order that can be cancelled.");
            return;
        }
        for (int i = 0; i < cancellable.size(); i++) {
            System.out.println((i + 1) + ". " + cancellable.get(i)
                    + " at " + cancellable.get(i).getRestaurent().getName());
        }
        int choice = readInt(scanner, "Order to cancel (0 to go back): ");
        if (choice >= 1 && choice <= cancellable.size()) {
            Order order = cancellable.get(choice - 1);
            if (order.cancel()) {
                System.out.println("Order #" + order.getId() + " cancelled.");
            } else {
                System.out.println("This order can no longer be cancelled.");
            }
        }
    }

    // ------------------------------------------------------------------
    // Restaurant owner operations
    // ------------------------------------------------------------------

    private static void ownerMenu(Scanner scanner, FootDelivary platform,
                                  RestaurantOwner owner) {
        Restaurent restaurent = owner.getRestaurent();
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println();
            System.out.println("----- Restaurant owner menu: " + owner.getName() + " -----");
            System.out.println("1. Display my information");
            System.out.println("2. My restaurant and its menu");
            System.out.println("3. Add a food item");
            System.out.println("4. Remove a food item");
            System.out.println("5. Change a food item availability");
            System.out.println("6. Orders of my restaurant");
            System.out.println("7. Update an order status");
            System.out.println("8. Platform statistics");
            System.out.println("0. Logout");
            int choice = readInt(scanner, "Your choice: ");

            switch (choice) {
                case 1:
                    owner.displayInfo();
                    break;
                case 2:
                    restaurent.displayInfo();
                    restaurent.displayMenu();
                    break;
                case 3: {
                    String name = readLine(scanner, "Food item name: ");
                    String description = readLine(scanner, "Description: ");
                    double price = readDouble(scanner, "Price (DZD): ");
                    if (name.isEmpty() || price < 0) {
                        System.out.println("Invalid name or price, item not added.");
                    } else {
                        FoodItem item = owner.addFoodItem(name, description, price);
                        System.out.println("Added to the menu: " + item);
                    }
                    break;
                }
                case 4: {
                    FoodItem item = chooseMenuItem(scanner, restaurent);
                    if (item != null && owner.removeFoodItem(item.getName())) {
                        System.out.println(item.getName() + " removed from the menu.");
                    }
                    break;
                }
                case 5: {
                    FoodItem item = chooseMenuItem(scanner, restaurent);
                    if (item != null) {
                        boolean available = item.toggleAvailability();
                        System.out.println(item.getName() + " is now "
                                + (available ? "available." : "unavailable."));
                    }
                    break;
                }
                case 6:
                    displayOrders(platform.getOrdersOfRestaurent(restaurent),
                            "Your restaurant has no orders yet.");
                    break;
                case 7:
                    updateRestaurantOrder(scanner,
                            platform.getOrdersOfRestaurent(restaurent));
                    break;
                case 8:
                    platform.displayStatistics();
                    break;
                case 0:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    /** Owner side of the operations: PENDING -&gt; PREPARING -&gt; READY. */
    private static void updateRestaurantOrder(Scanner scanner,
                                              ArrayList<Order> orders) {
        ArrayList<Order> active = activeOrders(orders);
        if (active.isEmpty()) {
            System.out.println("No active order to update.");
            return;
        }
        Order order = chooseOrder(scanner, active);
        if (order == null) {
            return;
        }
        switch (order.getStatus()) {
            case PENDING:
                System.out.println("1. Start preparing");
                System.out.println("2. Cancel the order");
                System.out.println("0. Go back");
                int pendingChoice = readInt(scanner, "Your choice: ");
                if (pendingChoice == 1) {
                    order.updateStatus(OrderStatus.PREPARING);
                    System.out.println("Order #" + order.getId() + " is now Preparing.");
                } else if (pendingChoice == 2 && order.cancel()) {
                    System.out.println("Order #" + order.getId() + " cancelled.");
                }
                break;
            case PREPARING:
                System.out.println("1. Mark as ready for delivery");
                System.out.println("2. Cancel the order");
                System.out.println("0. Go back");
                int preparingChoice = readInt(scanner, "Your choice: ");
                if (preparingChoice == 1) {
                    order.updateStatus(OrderStatus.READY);
                    System.out.println("Order #" + order.getId() + " is now Ready.");
                } else if (preparingChoice == 2 && order.cancel()) {
                    System.out.println("Order #" + order.getId() + " cancelled.");
                }
                break;
            case READY:
                System.out.println("The order is ready and waiting for the delivery agent.");
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("The order is already out for delivery.");
                break;
            default:
                System.out.println("This order is finished.");
        }
    }

    // ------------------------------------------------------------------
    // Delivery agent operations
    // ------------------------------------------------------------------

    private static void agentMenu(Scanner scanner, FootDelivary platform,
                                  DeliveryAgent agent) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println();
            System.out.println("----- Delivery agent menu: " + agent.getName() + " -----");
            System.out.println("1. Display my information");
            System.out.println("2. My assigned orders");
            System.out.println("3. Update a delivery status");
            System.out.println("4. Change my availability");
            System.out.println("5. Platform statistics");
            System.out.println("0. Logout");
            int choice = readInt(scanner, "Your choice: ");

            switch (choice) {
                case 1:
                    agent.displayInfo();
                    break;
                case 2:
                    displayOrders(platform.getOrdersOfAgent(agent),
                            "You have no assigned orders.");
                    break;
                case 3:
                    updateDelivery(scanner, platform.getOrdersOfAgent(agent));
                    break;
                case 4:
                    agent.setAvailable(!agent.isAvailable());
                    System.out.println("You are now "
                            + (agent.isAvailable() ? "available." : "unavailable."));
                    break;
                case 5:
                    platform.displayStatistics();
                    break;
                case 0:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    /** Agent side of the operations: READY -&gt; OUT_FOR_DELIVERY -&gt; DELIVERED. */
    private static void updateDelivery(Scanner scanner, ArrayList<Order> orders) {
        ArrayList<Order> active = activeOrders(orders);
        if (active.isEmpty()) {
            System.out.println("No active delivery to update.");
            return;
        }
        Order order = chooseOrder(scanner, active);
        if (order == null) {
            return;
        }
        switch (order.getStatus()) {
            case PENDING:
            case PREPARING:
                System.out.println("The restaurant has not finished this order yet ("
                        + order.getStatus() + ").");
                break;
            case READY:
                System.out.println("1. Pick up and go out for delivery");
                System.out.println("0. Go back");
                if (readInt(scanner, "Your choice: ") == 1) {
                    order.updateStatus(OrderStatus.OUT_FOR_DELIVERY);
                    System.out.println("Order #" + order.getId()
                            + " is now Out for delivery.");
                }
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("1. Mark as delivered");
                System.out.println("0. Go back");
                if (readInt(scanner, "Your choice: ") == 1) {
                    order.updateStatus(OrderStatus.DELIVERED);
                    System.out.println("Order #" + order.getId() + " delivered. Well done!");
                }
                break;
            default:
                System.out.println("This order is finished.");
        }
    }

    // ------------------------------------------------------------------
    // Shared helpers
    // ------------------------------------------------------------------

    /** Asks the user to pick a restaurant from the numbered list. */
    private static Restaurent chooseRestaurent(Scanner scanner, FootDelivary platform) {
        platform.displayRestaurents();
        ArrayList<Restaurent> restaurents = platform.getRestaurents();
        int choice = readInt(scanner, "Restaurant number (0 to go back): ");
        if (choice < 1 || choice > restaurents.size()) {
            if (choice != 0) {
                System.out.println("Invalid restaurant number.");
            }
            return null;
        }
        return restaurents.get(choice - 1);
    }

    /** Asks the user to pick an item from a restaurant menu. */
    private static FoodItem chooseMenuItem(Scanner scanner, Restaurent restaurent) {
        restaurent.displayMenu();
        ArrayList<FoodItem> menu = restaurent.getMenu();
        int choice = readInt(scanner, "Item number (0 to go back): ");
        if (choice < 1 || choice > menu.size()) {
            if (choice != 0) {
                System.out.println("Invalid item number.");
            }
            return null;
        }
        return menu.get(choice - 1);
    }

    /** @return the orders that are neither delivered nor cancelled. */
    private static ArrayList<Order> activeOrders(ArrayList<Order> orders) {
        ArrayList<Order> active = new ArrayList<>();
        for (Order order : orders) {
            if (!order.isFinished()) {
                active.add(order);
            }
        }
        return active;
    }

    /** Asks the user to pick an order from the numbered list. */
    private static Order chooseOrder(Scanner scanner, ArrayList<Order> orders) {
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            System.out.println((i + 1) + ". " + order + " - "
                    + order.getCustomer().getName() + " / "
                    + order.getRestaurent().getName());
        }
        int choice = readInt(scanner, "Order number (0 to go back): ");
        if (choice < 1 || choice > orders.size()) {
            return null;
        }
        return orders.get(choice - 1);
    }

    /** Displays a list of orders, or a message when it is empty. */
    private static void displayOrders(ArrayList<Order> orders, String emptyMessage) {
        if (orders.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Order order : orders) {
            order.displayInfo();
            System.out.println();
        }
    }

    /** Reads a whole line of text (empty string at end of input). */
    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    /** Reads an integer, asking again while the input is not a number. */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            String input = readLine(scanner, prompt);
            if (input.isEmpty()) {
                return 0;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
        }
    }

    /** Reads a decimal number, asking again while the input is invalid. */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            String input = readLine(scanner, prompt);
            if (input.isEmpty()) {
                return -1;
            }
            try {
                return Double.parseDouble(input.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Please type a number, for example 650 or 650.50.");
            }
        }
    }
}
