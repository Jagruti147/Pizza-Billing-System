package bill;

public class DeluxePizza extends Pizza {

    public DeluxePizza(boolean veg) {
        super(veg);

        if (veg) {
            this.price = 550;
        } else {
            this.price = 650;
        }

        this.basePizzaPrice = this.price;
    }

    @Override
    public void addExtraCheese() {
        System.out.println("Extra Cheese is already included in Deluxe Pizza.");
    }

    @Override
    public void addExtraToppings() {
        System.out.println("Extra Toppings are already included in Deluxe Pizza.");
    }
}