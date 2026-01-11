import java.util.Scanner;

class Pizza {
    protected int price;
    protected boolean veg;

    public Pizza(boolean veg) {
        this.veg = veg;
        if (veg) {
            price = 300;
        } else {
            price = 400;
        }
    }

    public void addExtraCheese() {
        price += 50;
        System.out.println("Extra Cheese Added: 50");
    }

    public void addExtraToppings() {
        price += 70;
        System.out.println("Extra Toppings Added: 70");
    }

    public void takeAway() {
        price += 20;
        System.out.println("Take Away Charges: 20");
    }

    public void getBill() {
        System.out.println("Total Bill: " + price);
    }
}

class DeluxePizza extends Pizza {
    public DeluxePizza(boolean veg) {
        super(veg);
        if (veg) {
            price = 550;
        } else {
            price = 650;
        }
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Pizza Bill Generator");
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");
        System.out.println("3. Deluxe Veg Pizza");
        System.out.println("4. Deluxe Non-Veg Pizza");
        System.out.print("Choose option: ");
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
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("Add Extra Cheese? (1 = Yes, 0 = No): ");
        if (sc.nextInt() == 1) pizza.addExtraCheese();

        System.out.println("Add Extra Toppings? (1 = Yes, 0 = No): ");
        if (sc.nextInt() == 1) pizza.addExtraToppings();

        System.out.println("Take Away? (1 = Yes, 0 = No): ");
        if (sc.nextInt() == 1) pizza.takeAway();

        pizza.getBill();
        sc.close();
    }
}