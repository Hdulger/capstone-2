
import Toppings.Crust;
import Toppings.Size;

import java.util.ArrayList;
import java.util.Scanner;

public class PizzaShopMain {
    public static void main(String[] args) {
//        ArrayList<Drink> drinks= new ArrayList<>();
//        drinks.add(new Drink("Coffe", Size.LARGE));
//        drinks.add(new Drink("water", Size.SMALL));
//
//        for (Drink d: drinks){
//            System.out.println(d.getName()+" "+
//            d.getPrice());
        Scanner scanner= new Scanner(System.in);

        homeScreen(scanner);
        }


    public static void homeScreen(Scanner scanner)  {
        int choice;
        String screen= """
                Please enter your choice:
                1)New Order
                0)Exit
                """;

        boolean x=false;
        do {
            System.out.println(screen);
            choice=scanner.nextInt();
            switch (choice) {
                case 1 -> OrderScreen(scanner);
                case 0 ->x=true;
                default -> System.out.println("Please enter a valid query");

            }
        }while(!x);

        }

    private static void OrderScreen(Scanner scanner) {
        int choice;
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
            choice=scanner.nextInt();
            switch (choice) {
                case 1 -> addPizza();
                case 2 ->addDrink();
                case 3-> addGarlicKnots();
                case 4-> orderDetail_Price();
                case 0 -> x=true;//cancelOrder(scanner);
                default -> System.out.println("Please enter a valid query");

            }
        }while(!x);

    }



    private static void addPizza(ArrayList<Order> pizzas, Scanner scanner) {
        String crustChoice;
        String crust = """
        -------Crust------------Size--------Premium Toppings---------RegularToppings------Sauce-------Sides----
                Thin            Small     Meats     | Cheese          Onions               Marinara   Red Pepper
                Regular         Medium    Pepperoni | Mozzarella      Mushrooms            Alfredo
                Thick           Large     Sausage   | Parmesan        Bell Peppers         Pesto
                Cauliflower               Ham       | Ricotta         Olives               BBQ
                                          Bacon     | Goat Cheese     Tomatoes             Buffalo
                                          Chicken   | Feta            Spinach              Olive Oil
                                          Meatball                    Basil
                                                                      Pineapple
                                                                      Anchovies
               ---Other Prodcuts----
               Drinks              Garlic Knot
          S=$2.00/M=$2.50/L=$3.00    $1.50
               Coca Cola
               Lemonade
               Water
                """;
        crustChoice =scanner.nextLine();

        Crust crusty = switch (crustChoice) {
            case "1" -> Crust.THIN;
            case "2" -> Crust.REGULAR;
            case "3"-> Crust.THICK;
            case "4" -> Crust.CAULIFLOWER;
            default ->System.out.println("Please enter a valid query");
        };
    }
    private static void addDrink() {
    }
    private static void addGarlicKnots() {
    }
    private static void orderDetail_Price() {
    }

    private static void cancelOrder(Scanner scanner) {
        //remove the order from the list and go back to home screen

        homeScreen(scanner);
    }



}


