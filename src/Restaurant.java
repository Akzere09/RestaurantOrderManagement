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
}
