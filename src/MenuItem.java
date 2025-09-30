public class MenuItem {
    public String name, category;
    public double price, calories, protein, carbs, fat;

    public MenuItem(String name, String category, double price, double calories, double protein, double carbs, double fat) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    public String toString() {
        return name + " (" + category + ") - ₹" + price + " | " + calories + " cal";
    }
}