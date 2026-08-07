package bill;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("     Welcome to Pizza Mania 🍕");
        System.out.println("====================================");

        System.out.println("\nChoose Your Pizza:");
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");
        System.out.println("3. Deluxe Veg Pizza");
        System.out.println("4. Deluxe Non-Veg Pizza");
        System.out.print("\nEnter your choice: ");

        int choice = sc.nextInt();

        Pizza pizza = null;

        switch (choice) {

            case 1:
                pizza = new Pizza(true);
                break;

            case 2:
                pizza = new Pizza(false);
                break;

            case 3:
                pizza = new DeluxePizza(true);
                break;

            case 4:
                pizza = new DeluxePizza(false);
                break;

            default:
                System.out.println("Invalid Choice!");
                sc.close();
                return;
        }

        pizza.addExtraCheese();
        pizza.addExtraToppings();
        pizza.takeAway();
        pizza.getBill();

        sc.close();
    }
}