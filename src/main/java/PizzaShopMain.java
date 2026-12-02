
import Enums.Crust;
import Enums.Flavor;
import Enums.Size;

import java.util.ArrayList;
import java.util.Scanner;

public class PizzaShopMain {
    public static void main(String[] args) {
//        ArrayList<Drink> drinks = new ArrayList<>();
//        drinks.add(new Drink(Flavor.Juice, Size.LARGE));
//        drinks.add(new Drink(Flavor.Water, Size.SMALL));
//
//
//        for (Drink d : drinks) {
//            System.out.println(d.getFlavor() + " " +
//                    d.getPrice());
//
//
//            //homeScreen(scanner);
//        }

        ArrayList<Order> orders=new ArrayList<>();
        Order order1=new Order();
        order1.addItem(new Drink(Flavor.Juice, Size.LARGE));
        order1.addItem(new Drink(Flavor.Water, Size.SMALL));
        order1.addItem(new Pizza(Crust.CAULIFLOWER, Size.SMALL));
        order1.addItem(new GarlicKnots());
        orders.add(order1);

        for (Order o:orders){
            System.out.println(o.getDrinks()+" "+o.getPizzas()+" "+o.getGarlicKnots()+"\n"+o.getPrice());

        }


        }

//        System.out.println(order1.drinks());
//        System.out.println(order1.getPrice());

//    public static void homeScreen(Scanner scanner)  {
//        int choice;
//        String screen= """
//                Please enter your choice:
//                1)New Order
//                0)Exit
//                """;
//
//        boolean x=false;
//        do {
//            System.out.println(screen);
//            choice=scanner.nextInt();
//            switch (choice) {
//                case 1 -> OrderScreen(scanner);
//                case 0 ->x=true;
//                default -> System.out.println("Please enter a valid query");
//
//            }
//        }while(!x);
//
//        }
//
//    private static void OrderScreen(Scanner scanner) {
//        ArrayList <Order> orders=new ArrayList<>();
//        String choice;
//        String screen= """
//                Please enter your choice:
//                1) Add Pizza
//                2) Add Drink
//                3) Add Garlic Knots
//                4) Checkout
//                0) Cancel Order
//                """;
//
//        boolean x=false;
//        do {
//            System.out.println(screen);
//            choice=scanner.nextLine();
//            switch (choice) {
//                case "1" -> addPizza(orders, scanner);
//                case "2" ->addDrink();
//                case "3"-> addGarlicKnots();
//                case "4"-> orderDetail_Price();
//                case "0" -> x=true;//cancelOrder(scanner);
//                default -> System.out.println("Please enter a valid query!");
//
//            }
//        }while(!x);
//
//    }
//
//
//
//    public static void addPizza(ArrayList<Order> pizzas, Scanner scanner) {
//
//        String crust = """
//        -------Crust------------Size--------Premium Toppings---------RegularToppings------Sauce-------Sides----
//                Thin            Small     Meats     | Cheese          Onions               Marinara   Red Pepper
//                Regular         Medium    Pepperoni | Mozzarella      Mushrooms            Alfredo
//                Thick           Large     Sausage   | Parmesan        Bell Peppers         Pesto
//                Cauliflower               Ham       | Ricotta         Olives               BBQ
//                                          Bacon     | Goat Cheese     Tomatoes             Buffalo
//                                          Chicken   | Feta            Spinach              Olive Oil
//                                          Meatball                    Basil
//                                                                      Pineapple
//                                                                      Anchovies
//                """;
//        System.out.println("Please enter your crust choice by its initial");
//        String crustChoice=scanner.nextLine();
//        boolean done=false;
//        Crust crusty = null;
//        do {
//            System.out.println(crust);
//            switch (crustChoice) {
//                case "1" -> crusty = Crust.THIN;
//                case "2" -> crusty = Crust.REGULAR;
//                case "3" -> crusty = Crust.THICK;
//                case "4" -> crusty = Crust.CAULIFLOWER;
//                default ->done=false;
//            }
//        }while(!done);
//
//        String ocrustChoice=scanner.nextLine();
//
//
//    }
//    public static void addDrink(ArrayList<Drink>drinks, Scanner scanner) {
//        String drinkDisplay= """
//                 ---Other Products----
//                     Drinks
//                S=$2.00/M=$2.50/L=$3.00
//                     Coca Cola
//                     Lemonade
//                     Water
//                     Please enter your choice of drink(C/L/W):
//                """;
//        System.out.println(drinkDisplay);
//        String typeChoice=scanner.nextLine();
//        String drink=switch (typeChoice){
//            case "C" ->"Coca Cola";
//            case "L"->"Lemonade";
//            case "W" -> "Water";
//            default -> null;
//        };
//        if(drink==null){
//            System.out.println("Please check your input and try again.");
//        }
//        System.out.println("Please enter your drink size(S/M/L):");
//        String sizeChoice=scanner.nextLine();
//        Size size=switch (sizeChoice){
//            case "S"->Size.SMALL;
//            case "M"->Size.MEDIUM;
//            case "L"->Size.LARGE;
//            default -> null;
//        };
//        if (size==null){
//            System.out.println("Please check drink size and try again.");
//        }
//
//
//
//    }
//    private static void addGarlicKnots() {
//    }
//    private static void orderDetail_Price() {
//    }
//
//    private static void cancelOrder(Scanner scanner) {
//        //remove the order from the list and go back to home screen
//
//        homeScreen(scanner);
//    }



}


