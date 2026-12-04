import Enums.*;
import Toppings.Cheese;
import Toppings.Meat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.regex.Pattern;

public class PizzaShopMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        homeScreen(scanner);
    }

    public static void homeScreen(Scanner scanner) {
        String choice;
        String screen = """
                Please enter your choice:
                1)New Order
                0)Exit
                """;

        boolean x = false;
        do {
            System.out.print(screen);
            choice = scanner.nextLine();
            switch (choice) {
                case "1" -> OrderScreen(scanner);
                case "0" -> x = true;
                default -> System.out.println("Please enter a valid query");

            }
        } while (!x);

    }

    private static void OrderScreen(Scanner scanner) {
        Order orders = new Order();

        String choice;
        String screen = """
                Please enter your choice:
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
                0) Cancel Order
                """;

        boolean x = false;
        do {
            System.out.print(screen);
            choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addPizza(orders, scanner);
                case "2" -> addDrink(orders, scanner);
                case "3" -> addGarlicKnots(orders, scanner);
                case "4" -> orderDetail_Price(orders);
                case "0" -> x = true;
                default -> System.out.println("Please enter a valid query!");

            }
        } while (!x);

    }


    public static void addPizza(Order order, Scanner scanner) {
        String crust = """
                -------Crust------------Size--------Premium Toppings---------RegularToppings------Sauce-------Sides----
                     1-Thin            Small     Meats       |    Cheese        T12-Onions       A-Marinara  R-Red Pepper
                     2-Regular         Medium    T1-Pepperoni| T7-Mozzarella    T13-Mushrooms    B-Alfredo   P-Parmesan
                     3-Thick           Large     T2-Sausage  | T8-Parmesan      T14-Bell Peppers C-Pesto
                     4-Cauliflower               T3-Ham      | T9-Ricotta       T15-Olives       D-BBQ
                                                 T4-Bacon    | T10-Goat Cheese  T16-Tomatoes     E-Buffalo
                                                 T5-Chicken  | T11-Feta         T17-Spinach      F-Olive Oil
                                                 T6-Meatball                    T18-Basil
                                                                                T19-Pineapple
                Please enter your crust choice (1-4):                           T20-Anchovies
                """;

        Crust crusty = null;
        do {
            System.out.print(crust);
            String crustChoice = scanner.nextLine().trim();
            switch (crustChoice) {
                case "1" -> crusty = Crust.THIN;
                case "2" -> crusty = Crust.REGULAR;
                case "3" -> crusty = Crust.THICK;
                case "4" -> crusty = Crust.CAULIFLOWER;
                default -> System.out.println("Invalid entry");
            }
        } while (crusty == null);

        Size sizeInput = null;

        do {
            System.out.print("Please enter size(S/M/L)");
            String size = scanner.nextLine().trim().toUpperCase();

            switch (size) {
                case "S" -> sizeInput = Size.SMALL;
                case "M" -> sizeInput = Size.MEDIUM;
                case "L" -> sizeInput = Size.LARGE;
                default -> System.out.println("Please enter a valid input");

            }
        } while (sizeInput == null);
        Pizza pizza = new Pizza(crusty, sizeInput);


        HashMap<String, MeatChoice> meats = new HashMap<>();
        meats.put("T1", MeatChoice.PEPPERONI);
        meats.put("T2", MeatChoice.SAUSAGE);
        meats.put("T3", MeatChoice.HAM);
        meats.put("T4", MeatChoice.BACON);
        meats.put("T5", MeatChoice.CHICKEN);
        meats.put("T6", MeatChoice.MEATBALL);

        HashMap<String, CheeseChoice> cheeses = new HashMap<>();
        cheeses.put("T7", CheeseChoice.MOZZARELLA);
        cheeses.put("T8", CheeseChoice.PARMESAN);
        cheeses.put("T9", CheeseChoice.RICOTTA);
        cheeses.put("T10", CheeseChoice.GOAT_CHEESE);
        cheeses.put("T11", CheeseChoice.FETA);

        HashMap<String, RegularTopping> regularToppings = new HashMap<>();
        regularToppings.put("T12", RegularTopping.ONIONS);
        regularToppings.put("T13", RegularTopping.MUSHROOMS);
        regularToppings.put("T14", RegularTopping.BELL_PEPPERS);
        regularToppings.put("T15", RegularTopping.OLIVES);
        regularToppings.put("T16", RegularTopping.TOMATOES);
        regularToppings.put("T17", RegularTopping.SPINACH);
        regularToppings.put("T18", RegularTopping.BASIL);
        regularToppings.put("T19", RegularTopping.PINEAPPLE);
        regularToppings.put("T20", RegularTopping.ANCHOVIES);

        System.out.print("Please enter the toppings separated by comma(T1, T2):");
        System.out.print("Which meats would you like (T1-T6)? ");
        String meatInput = scanner.nextLine().toUpperCase();

        System.out.print("Which cheeses would you like (T7-T11)? ");
        String cheeseInput = scanner.nextLine().toUpperCase();

        System.out.print("Which regular toppings would you like (T12-T20)? ");
        String regularInput = scanner.nextLine().toUpperCase();

        System.out.print("Which selected meats would you like extra? ");
        String extraMeatInput = scanner.nextLine().toUpperCase();

        HashSet<String> extraMeats = new HashSet<>();
        for (String t1T6 : extraMeatInput.split(",")) {
            extraMeats.add(t1T6.trim());
        }

        System.out.print("Which selected cheeses would you like extra? ");
        String extraCheeseInput = scanner.nextLine().toUpperCase();

        HashSet<String> extraCheeses = new HashSet<>();
        for (String t7T11 : extraCheeseInput.split(",")) {
            extraCheeses.add(t7T11.trim());
        }

        String[] toppingChoices = (meatInput + "," + cheeseInput + "," + regularInput).split(",");

        for (String topping : toppingChoices) {
            topping = topping.trim();

            if (meats.containsKey(topping)) {
                MeatChoice meat = meats.get(topping);
                boolean extra = extraMeats.contains(topping);
                pizza.addPremiumToppings(new Meat(meat, extra, sizeInput));

            } else if (cheeses.containsKey(topping)) {
                CheeseChoice cheese = cheeses.get(topping);
                boolean extra = extraCheeses.contains(topping);
                pizza.addPremiumToppings(new Cheese(cheese, sizeInput, extra));

            } else if (regularToppings.containsKey(topping)) {
                RegularTopping regularTopping = regularToppings.get(topping);
                pizza.addRegularToppings(regularTopping);

            } else if (!topping.isBlank()) {
                System.out.println("Invalid topping: " + topping);
            }
        }


        Sauce sauce = null;
        do {
            System.out.print("What kind of sauce would you like(A-B): ");
            String sauceInput = scanner.nextLine().trim().toUpperCase();
            switch (sauceInput) {
                case "A" -> sauce = Sauce.MARINARA;
                case "B" -> sauce = Sauce.ALFREDO;
                case "C" -> sauce = Sauce.PESTO;
                case "D" -> sauce = Sauce.BBQ;
                case "E" -> sauce = Sauce.BUFFALO;
                case "F" -> sauce = Sauce.OLIVE_OIL;
                default -> System.out.println("Please enter a valid choice. What kind of sauce would you like(A-B): ");
            }
        } while (sauce == null);
        pizza.addSauce(sauce);


        HashSet<Side> sides = new HashSet<>();
        String sideInput = null;

        System.out.print("Would you like to add Parmesan(P) or Red Pepper(R)? Press N for no:");
        sideInput = scanner.nextLine().trim().toUpperCase();
        switch (sideInput) {
            case "P" -> sides.add(Side.PARMESAN);
            case "R" -> sides.add(Side.RED_PEPPER);
            case "N" -> {
            }
            default -> System.out.println("Please enter a valid entry");
        }
        pizza.setSide(sides);


        order.addItem(pizza);
    }


    public static void addDrink(Order order, Scanner scanner) {

        String drinkDisplay = """
                 ---Other Products----
                       Drinks
                S=$2.00/M=$2.50/L=$3.00
                     Pepsi
                     Lemonade
                     Water
                     Please enter your choice of drink(P/L/W):
                """;
        Flavor flavor = null;

        do {
            System.out.print(drinkDisplay);
            String typeChoice = scanner.nextLine().trim().toUpperCase();
            switch (typeChoice) {
                case "P" -> flavor = Flavor.Pepsi;
                case "L" -> flavor = Flavor.Lemonade;
                case "W" -> flavor = Flavor.Water;
                default -> System.out.println("Please enter a valid input");
            }
        } while (flavor == null);

        Size size = null;
        do {
            System.out.print("Please enter your drink size(S/M/L):");
            String sizeChoice = scanner.nextLine().trim().toUpperCase();

            switch (sizeChoice) {
                case "S" -> size = Size.SMALL;
                case "M" -> size = Size.MEDIUM;
                case "L" -> size = Size.LARGE;
                default -> System.out.println("Please enter your drink size(S/M/L):");
            }
        } while (size == null);


        Drink drink = new Drink(flavor, size);
        order.addItem(drink);
        System.out.printf("Drinks total: $%.2f\n", order.getPrice());

    }

    private static void addGarlicKnots(Order order, Scanner scanner) {
        System.out.print("Would you like a garlic knot? (Y/N)");
        String garlicKnot = scanner.nextLine().trim().toUpperCase();
        if (garlicKnot.equalsIgnoreCase("Y")) {
            System.out.print("How many would you like?");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            double total = 0;
            if (quantity > 0) {

                for (int i = 0; i < quantity; i++) {

                    GarlicKnots garlicKnots = new GarlicKnots();
                    order.addItem(garlicKnots);
                    total = total + garlicKnots.getPrice();
                }

                System.out.print(quantity + " garlic knots added to your order\n");
                System.out.printf("Garlic knots total: $%.2f\n", total);
            } else {
                System.out.print("Please enter at least 1.");
            }
        } else if (garlicKnot.equalsIgnoreCase("N")) {
            System.out.print("Hmmm... Are you sure?");
        } else {
            System.out.println("Please enter Y or N.");
        }
        System.out.print("\n");


    }

    private static void orderDetail_Price(Order order) {


        System.out.print("Your total is: $" + order.getPrice());
        Receipt receipt=new Receipt();
        receipt.print(order);
    }


}


