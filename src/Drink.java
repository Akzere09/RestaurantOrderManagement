public class Drink extends FoodItem {

    public Drink(String name, double price, String category) {
        super(name, price, category);
    }

    @Override
    public void displayInfo() {
        System.out.println("Drink: " + getName());
        System.out.println("Price: " + getPrice() + " KZT");
        System.out.println("Category: " + getCategory());
    }
}
