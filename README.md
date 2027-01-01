# Food Delivery Application - OOP Mini Project

A Java console application that simulates an online food delivery platform
connecting customers, restaurants and delivery agents.

There is **no file storage**: all the data lives in memory (`ArrayList`
collections) and is recreated every time the program starts.

## Demo data

The program starts with 2 users of each type, 2 restaurants and 2 orders.

### Login accounts

| Role | Name | Username | Password |
|---|---|---|---|
| Customer | Amine Benali | `amine` | `amine123` |
| Customer | Sara Mansouri | `sara` | `sara123` |
| Restaurant Owner | Yacine Haddad | `yacine` | `yacine123` |
| Restaurant Owner | Lina Cherif | `lina` | `lina123` |
| Delivery Agent | Karim Boudiaf | `karim` | `karim123` |
| Delivery Agent | Nadia Saidi | `nadia` | `nadia123` |

### Restaurants

| Restaurant | Owner | Menu |
|---|---|---|
| Pizza Palace (Algiers Centre) | Yacine Haddad | Margherita Pizza, Pepperoni Pizza, Tiramisu, Seasonal Soup (unavailable) |
| Burger House (Bab Ezzouar) | Lina Cherif | Classic Burger, Cheese Burger, French Fries, Milkshake (unavailable) |

Seeded orders: Amine's order at Pizza Palace is *Preparing* and assigned to
Karim; Sara's order at Burger House is *Ready* and assigned to Nadia.

## Operations management

After login, each role gets its own menu:

- **Customer**: display information, browse restaurants, view a menu,
  place an order (item by item, with quantities), see his orders,
  cancel an order, platform statistics.
- **Restaurant Owner**: display information, restaurant and menu,
  add / remove a food item, change an item's availability,
  orders of the restaurant, update an order status
  (`Pending -> Preparing -> Ready`), platform statistics.
- **Delivery Agent**: display information, assigned orders,
  update a delivery status (`Ready -> Out for delivery -> Delivered`),
  change availability, platform statistics.

New customer orders are automatically assigned to the first available
delivery agent.

## OOP concepts used

- **Inheritance**: `Customer`, `RestaurantOwner` and `DeliveryAgent`
  extend the abstract class `User`.
- **Encapsulation**: private attributes, access through getters/setters;
  the password has no getter and is only checked at login.
- **Dynamic polymorphism**: `interactWithPlatform()` and `displayInfo()`
  are redefined in each subclass and called through `User` references.
- **Static polymorphism**: overloaded methods, for example
  `addFoodItem(...)`, `addItem(...)`, `registerUser(...)` and the
  `FoodItem` constructors.
- **Static members**: global counters `User.getTotalUsers()`,
  `Order.getTotalOrders()`, `Restaurent.getTotalRestaurents()` and
  `FoodItem.getTotalFoodItems()`, used for the platform statistics.
- **Constructors**: every object is fully initialised at creation.
- **Associations**: a customer has orders, an owner manages a restaurant,
  a restaurant has a menu of food items, an order links a customer, a
  restaurant, order items and a delivery agent, and the platform groups
  users, restaurants and orders.

## Project structure

```text
src/
  Users/        User (abstract), Customer, RestaurantOwner, DeliveryAgent
  restaurent/   Restaurent, FoodItem
  orders/       Order, OrderItem, OrderStatus
  platform/     FootDelivary (the platform: login + operations + statistics)
  main/         Main (demo data, login, role menus)
  module-info.java
```

Package and class names keep the spelling chosen at the start of the project.

## How to run

With Eclipse: import the project, then run `src/main/Main.java`.

From the command line, at the project root:

```bash
javac -d bin $(find src -name "*.java")
java --module-path bin -m Platform/main.Main
```
