public class Restaurant {

    private String name;
    private String address;
    private MenuItem[] menu;
    private Order[] orders;
    private int orderCount;
    public Restaurant(String name, String address, MenuItem[] menu) {
        this.name = name;
        this.address = address;
        this.menu = menu;
        this.orders = new Order[100];
        this.orderCount = 0;
    }
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public MenuItem[] getMenu() {
        return menu;
    }

    public Order[] getOrders() {
        return orders;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMenu(MenuItem[] menu) {
        this.menu = menu;
    }
   public void setOrders(Order[] orders) {
    this.orders = orders;
    this.orderCount = orders.length;
}
    public void addOrder(Order order) {
        if (orderCount < orders.length) {
            orders[orderCount] = order;
            orderCount++;
        } else {
            System.out.println("Order list is full!");
        }
    }
    public void displayMenu() {
        System.out.println("===== RESTAURANT MENU =====");

        for (MenuItem item : menu) {
            item.displayInfo();
            System.out.println("----------------");
        }
    }
    public void displayOrders() {
        System.out.println("===== RESTAURANT ORDERS =====");

        for (int i = 0; i < orderCount; i++) {
            orders[i].displayOrder();
            System.out.println("----------------");
        }
    }

// Search menu item by name
public MenuItem searchByName(String name) {
    for (MenuItem item : menu) {
        if (item.getName().equalsIgnoreCase(name)) {
            return item;
        }
    }
    return null;
}

// Filter menu items by category
public MenuItem[] filterByCategory(String category) {
    int count = 0;

    for (MenuItem item : menu) {
        if (item.getCategory().equalsIgnoreCase(category)) {
            count++;
        }
    }

    MenuItem[] result = new MenuItem[count];
    int index = 0;

    for (MenuItem item : menu) {
        if (item.getCategory().equalsIgnoreCase(category)) {
            result[index] = item;
            index++;
        }
    }

    return result;
}

// Sort menu items by price
public MenuItem[] sortByPrice() {
    MenuItem[] sorted = menu.clone();

    for (int i = 0; i < sorted.length - 1; i++) {
        for (int j = 0; j < sorted.length - i - 1; j++) {
            if (sorted[j].getPrice() > sorted[j + 1].getPrice()) {
                MenuItem temp = sorted[j];
                sorted[j] = sorted[j + 1];
                sorted[j + 1] = temp;
            }
        }
    }

    return sorted;
}
}
