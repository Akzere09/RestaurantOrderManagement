public abstract class FoodItem {

    private String name;
    private double price;
    private String category;

    public FoodItem(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public abstract void displayInfo();
@Override
public String toString() {
    return "FoodItem{name='" + name +
            "', price=" + price +
            ", category='" + category + "'}";
}

@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;

    FoodItem foodItem = (FoodItem) obj;

    return Double.compare(price, foodItem.price) == 0
            && name.equals(foodItem.name)
            && category.equals(foodItem.category);
}

@Override
public int hashCode() {
    return java.util.Objects.hash(name, price, category);
}}
