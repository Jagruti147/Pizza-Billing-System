
package bill;

import java.util.Scanner;

public class Pizza {

    protected int price;
    private boolean veg;

    protected int extraCheesePrice = 100;
    protected int extraToppingsPrice = 150;
    protected int backpackPrice = 20;

    protected int basePizzaPrice;

    private boolean isExtraCheeseAdded = false;
    private boolean isExtraToppingAdded = false;
    private boolean isTakeAwayAdded = false;

    Scanner sc = new Scanner(System.in);

    public Pizza(boolean veg) {

        this.veg = veg;

        if (veg) {
            price = 300;
        } else {
            price = 400;
        }

        basePizzaPrice = price;
    }

    public void addExtraCheese() {

        System.out.print("Do you want Extra Cheese (y/n): ");
        char choice = Character.toLowerCase(sc.next().charAt(0));

        if (choice == 'y') {
            isExtraCheeseAdded = true;
            price += extraCheesePrice;
        }
    }

    public void addExtraToppings() {

        System.out.print("Do you want Extra Toppings (y/n): ");
        char choice = Character.toLowerCase(sc.next().charAt(0));

        if (choice == 'y') {
            isExtraToppingAdded = true;
            price += extraToppingsPrice;
        }
    }

    public void takeAway() {

        System.out.print("Do you want Take Away (y/n): ");
        char choice = Character.toLowerCase(sc.next().charAt(0));

        if (choice == 'y') {
            isTakeAwayAdded = true;
            price += backpackPrice;
        }
    }

    public void getBill() {

        String bill = "\n----------- BILL -----------\n";

        bill += "Base Pizza : ₹" + basePizzaPrice + "\n";

        if (isExtraCheeseAdded)
            bill += "Extra Cheese : ₹" + extraCheesePrice + "\n";

        if (isExtraToppingAdded)
            bill += "Extra Toppings : ₹" + extraToppingsPrice + "\n";

        if (isTakeAwayAdded)
            bill += "Take Away : ₹" + backpackPrice + "\n";

        bill += "----------------------------\n";
        bill += "Total Amount : ₹" + price + "\n";
        bill += "----------------------------";

        System.out.println(bill);

        System.out.println("\nThank You! Visit Again 😊");
    }
}