import java.util.ArrayList;
import java.util.List;

class Pizza {
    private final String size; // Small, Medium, Large
    private final  double basePrice;
    private  final List<Topping> toppings;

    public Pizza(String size, double basePrice) {
        this.size = size;
        this.basePrice = basePrice;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public double calculatePrice() {
        double total = basePrice;
        for (Topping topping : toppings) {
            total += topping.getPrice();
        }
        return total;
    }

    public String getDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append(size).append(" Pizza (Base: ₹").append(basePrice).append(")\n");
        for (Topping topping : toppings) {
            sb.append(" + ").append(topping.getName()).append(" (₹").append(topping.getPrice()).append(")\n");
        }
        sb.append(" => Total: ₹").append(calculatePrice()).append("\n");
        return sb.toString();
    }
}

