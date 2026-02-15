public class BillGenerator {
    public static void main(String[] args) {
        Pizza pizza1 = new Pizza("Medium", 200);
        pizza1.addTopping(new Topping("Cheese", 50));
        pizza1.addTopping(new Topping("Olives", 40));

        Pizza pizza2 = new Pizza("Large", 300);
        pizza2.addTopping(new Topping("Mushrooms", 60));
        pizza2.addTopping(new Topping("Paneer", 70));

        Order order = new Order();
        order.addPizza(pizza1);
        order.addPizza(pizza2);

        order.printBill();
    }
}
