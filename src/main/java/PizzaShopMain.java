
import Enums.Crust;
import Enums.Flavor;
import Enums.Size;
import Interfaces.Toppings;
import Toppings.Meat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;


public class PizzaShopMain {
    public static void main(String[] args) {
      Scanner scanner=new Scanner(System.in);

            homeScreen(scanner);
       }

    public static void homeScreen(Scanner scanner)  {
        String choice;
        String screen= """
                Please enter your choice:
                1)New Order
                0)Exit
                """;

        boolean x=false;
        do {
            System.out.println(screen);
            choice=scanner.nextLine();
            switch (choice) {
                case "1" -> OrderScreen(scanner);
                case "0" ->x=true;
                default -> System.out.println("Please enter a valid query");

            }
        }while(!x);

        }

    private static void OrderScreen(Scanner scanner) {
        Order orders= new Order();
        ArrayList<Drink> drinks=new ArrayList<>();
        String choice;
        String screen= """
                Please enter your choice:
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
                0) Cancel Order
                """;

        boolean x=false;
        do {
            System.out.println(screen);
            choice=scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addPizza(orders, scanner);
                case "2" ->addDrink(orders, scanner);
                case "3"-> addGarlicKnots(orders, scanner);
                case "4"-> orderDetail_Price(orders);
                case "0" -> x=true;//cancelOrder(scanner);
                default -> System.out.println("Please enter a valid query!");

            }
        }while(!x);

    }



    public static void addPizza(Order order, Scanner scanner) {
        HashMap<String, String> toppingsByCode = new HashMap<>();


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
            System.out.println(crust);
            String crustChoice=scanner.nextLine().trim();
            switch (crustChoice) {
                case "1" -> crusty = Crust.THIN;
                case "2" -> crusty = Crust.REGULAR;
                case "3" -> crusty = Crust.THICK;
                case "4" -> crusty = Crust.CAULIFLOWER;
                default -> System.out.println("Invalid entry");
            }
            if(crust!=null)
                System.out.println("Please enter size(S/M/L)");
                String size=scanner.nextLine().trim().toUpperCase();
                Size sizeInput=switch (size){
                case "S" ->Size.SMALL;
                case "M"->Size.MEDIUM;
                case "L"->Size.LARGE;
                default -> null;

            };

        if(sizeInput==null){
            System.out.println("Please enter a valid input.");
        }
        System.out.println("Please enter the Topping Choice starting by meat choice and by comma:");
        String toppings=scanner.nextLine().trim().toUpperCase();
        if(!toppings.isBlank()){
            String[] toppingChoices=toppings.split(Pattern.quote(","));
        }
        //Meats
        toppingsByCode.put("T1", "Pepperoni");
        toppingsByCode.put("T2", "Sausage");
        toppingsByCode.put("T3", "Ham");
        toppingsByCode.put("T4", "Bacon");
        toppingsByCode.put("T5", "Chicken");
        toppingsByCode.put("T6", "Meatball");
        // Cheese
        toppingsByCode.put("T7", "Mozzarella");
        toppingsByCode.put("T8", "Parmesan");
        toppingsByCode.put("T9", "Ricotta");
        toppingsByCode.put("T10", "Goat Cheese");
        toppingsByCode.put("T11", "Feta");
        // Regular toppings
        toppingsByCode.put("T12", "Onions");
        toppingsByCode.put("T13", "Mushrooms");
        toppingsByCode.put("T14", "Bell Peppers");
        toppingsByCode.put("T15", "Olives");
        toppingsByCode.put("T16", "Tomatoes");
        toppingsByCode.put("T17", "Spinach");
        toppingsByCode.put("T18", "Basil");
        toppingsByCode.put("T19", "Pineapple");
        toppingsByCode.put("T20", "Anchovies");


        System.out.println("What kind of sauce would you like ");
        String sauce=scanner.nextLine();

        System.out.println("Would you like a side? (Y/N)");
        String side=scanner.nextLine();
        if("Y".equalsIgnoreCase(side)){
           // Order order1=
        } else if("N".equalsIgnoreCase(side)) {
            //don`t add
        }else{
            System.out.println("Please enter a valid input.");
        }

        Pizza pizza=new Pizza(crusty, sizeInput);


        order.addItem(new Pizza(crusty, sizeInput));

    }
    public static void addDrink(Order order, Scanner scanner) {

        String drinkDisplay= """
                 ---Other Products----
                       Drinks
                S=$2.00/M=$2.50/L=$3.00
                     Pepsi
                     Lemonade
                     Water
                     Please enter your choice of drink(P/L/W):
                """;
        boolean done=false;
        do {
            System.out.println(drinkDisplay);
            String typeChoice = scanner.nextLine().trim().toUpperCase();
            Flavor flavor = switch (typeChoice) {
                case "C" -> Flavor.Pepsi;
                case "L" -> Flavor.Lemonade;
                case "W" -> Flavor.Water;
                default -> null;
            };
            if (flavor == null) {
                done=true;
                System.out.println("Please check your input and try again.");
            }
            System.out.println("Please enter your drink size(S/M/L):");
            String sizeChoice = scanner.nextLine().trim().toUpperCase();
            Size size = switch (sizeChoice) {
                case "S" -> Size.SMALL;
                case "M" -> Size.MEDIUM;
                case "L" -> Size.LARGE;
                default -> null;
            };
            if (size == null) {
                System.out.println("Please check drink size and try again.");
            }
            order.addItem(new Drink(flavor, size));
        }while(!done);

        System.out.println(order.getPrice());
    }
    private static void addGarlicKnots(Order order, Scanner scanner) {
        System.out.println("Would you like a garlic knot? (Y/N)");
        String garlicKnot=scanner.nextLine().trim().toUpperCase();
        if (garlicKnot.equalsIgnoreCase("Y")) {
            System.out.println("How many would you like?");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            double  total=0;
            if (quantity > 0) {

                for (int i = 0; i < quantity; i++) {

                    GarlicKnots garlicKnots= new GarlicKnots();
                    order.addItem(garlicKnots);
                    total = total + garlicKnots.getPrice();
                }

                System.out.println(quantity+ " garlic knots added to your order");
                System.out.printf("Garlic knots total: $%.2f%n", total);
            } else {
                System.out.println("Please enter at least 1.");
            }
        } else if (garlicKnot.equalsIgnoreCase("N")) {
            System.out.println("Okay!");
        } else {
            System.out.println("Please enter Y or N.");
        }
        System.out.println("\n");




    }
    private static void orderDetail_Price( Order order) {


        System.out.println(order.getPrice());
    }




}


