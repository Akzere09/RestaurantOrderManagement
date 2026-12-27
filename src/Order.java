public class Order {

    private int orderId;
    private String customerName;
    private MenuItem item;
    private int quantity;

    public Order(int orderId, String customerName, MenuItem item, int quantity) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.item = item;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setItem(MenuItem item) {
        this.item = item;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public double calculateTotal() {
        return item.getPrice() * quantity;
    }
    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Item: " + item.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: " + calculateTotal() + " KZT");
    }
    @Override
    public String toString() {
        return "Order ID: " + orderId
                + ", Customer: " + customerName
                + ", Item: " + item.getName()
                + ", Quantity: " + quantity
                + ", Total: " + calculateTotal();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Order)) return false;

        Order other = (Order) obj;
        return orderId == other.orderId;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(orderId);
    }
}
