import java.util.ArrayList;
import java.util.List;

class Order {
    private final List<Pizza> pizzas;

    public Order() {
        pizzas = new ArrayList<>();
    }

    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    public double calculateTotalBill() {
        double total = 0;
        for (Pizza pizza : pizzas) {
            total += pizza.calculatePrice();
        }
        return total;
    }

    public void printBill() {
        System.out.println("------ Pizza Bill ------");
        for (Pizza pizza : pizzas) {
            System.out.println(pizza.getDetails());
        }
        System.out.println("Grand Total: ₹" + calculateTotalBill());
        System.out.println("------------------------");
    }
}
