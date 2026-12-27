public class Main {
    public static void main(String[] args) {

        // Create menu items
        MenuItem burger = new MenuItem("Burger", 2500, "Fast Food");
        MenuItem pizza = new MenuItem("Pizza", 3500, "Italian Food");
        MenuItem pasta = new MenuItem("Pasta", 3000, "Italian Food");

        // Create menu
        MenuItem[] menu = {burger, pizza, pasta};

        // Create restaurant
        Restaurant restaurant = new Restaurant(
                "AITU Restaurant",
                "Astana, Kazakhstan",
                menu
        );

        // Create orders
        Order order1 = new Order(1, "Alex", burger, 2);
        Order order2 = new Order(2, "Maria", pizza, 1);

        // Add orders to restaurant
        restaurant.addOrder(order1);
        restaurant.addOrder(order2);

        // Display restaurant information
        System.out.println("===== AITU RESTAURANT =====");

        restaurant.displayMenu();
        
// Filter menu by category
System.out.println("===== FILTER BY CATEGORY =====");
MenuItem[] italianFood = restaurant.filterByCategory("Italian Food");

for (MenuItem item : italianFood) {
    item.displayInfo();
}

// Sort menu by price
System.out.println("===== MENU SORTED BY PRICE =====");
MenuItem[] sortedMenu = restaurant.sortByPrice();

for (MenuItem item : sortedMenu) {
    item.displayInfo();
}
        // Search menu item by name
System.out.println("===== SEARCH BY NAME =====");

MenuItem foundItem = restaurant.searchByName("Pizza");

if (foundItem != null) {
    foundItem.displayInfo();
} else {
    System.out.println("Item not found.");
}
        restaurant.displayOrders();

        // Compare prices
        System.out.println("===== PRICE COMPARISON =====");

        if (burger.getPrice() > pizza.getPrice()) {
            System.out.println("Burger is more expensive.");
               } else {
            System.out.println("Pizza is more expensive.");
        }

        // Demonstrating polymorphism
        System.out.println("===== POLYMORPHISM =====");

        FoodItem[] items = {
                new MenuItem("Burger", 2500, "Fast Food"),
                new Drink("Cola", 700, "Drinks")
        };

        for (FoodItem item : items) {
            item.displayInfo();
            System.out.println("----------------");
        }
    }
}

