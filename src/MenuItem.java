public class MenuItem extends FoodItem {

    public MenuItem(String name, double price, String category) {
        super(name, price, category);
    }

    @Override
    public void displayInfo() {
        System.out.println("Menu Item: " + getName());
        System.out.println("Price: " + getPrice() + " KZT");
        System.out.println("Category: " + getCategory());
    }
}
