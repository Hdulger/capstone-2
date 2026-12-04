**PIZZA-licious**
1. PIZZA-licious is an application for taking pizza orders. 
2. Customers can build a pizza, add drinks or garlic knots, and review the order total before checkout.

## How to Use
1. Start a new order from the main menu.
2. Select **Add Pizza** and choose a crust, size, toppings, and sauce.
3. Answer `Y` or `N` when asked if you want extra meat or cheese.
4. Add more pizzas, drinks, or garlic knots if you’d like.
5. Select **Checkout**, review your order total, and confirm to save a text receipt.

## Code I’m Proud Of
```HashMap<String, MeatChoice> meats = new HashMap<>();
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


        System.out.print("Which meats would you like (T1-T6)? ");
        String meatInput = scanner.nextLine().toUpperCase();

        System.out.print("Which cheeses would you like (T7-T11)? ");
        String cheeseInput = scanner.nextLine().toUpperCase();

        System.out.print("Which regular toppings would you like (T12-T20)? ");
        String regularInput = scanner.nextLine().toUpperCase();

        System.out.print("Would you like extra meat (Y/N)? ");
        String extraMeatAnswer = scanner.nextLine().trim();
        boolean extraMeat = extraMeatAnswer.equalsIgnoreCase("Y");

        System.out.print("Would you like extra cheese? ");
        String extraCheeseInput = scanner.nextLine().toUpperCase();
        boolean extraCheese = extraMeatAnswer.equalsIgnoreCase("Y");
        String[] toppingChoices = (meatInput + "," + cheeseInput + "," + regularInput).split(",");


        for (String topping : toppingChoices) {
            topping = topping.trim();

            if (meats.containsKey(topping)) {
                MeatChoice meat = meats.get(topping);
                pizza.addPremiumToppings(new Meat(meat, extraMeat, sizeInput));

            } else if (cheeses.containsKey(topping)) {
                CheeseChoice cheese = cheeses.get(topping);
                pizza.addPremiumToppings(new Cheese(cheese, sizeInput, extraCheese));

            } else if (regularToppings.containsKey(topping)) {
                RegularTopping regularTopping = regularToppings.get(topping);
                pizza.addRegularToppings(regularTopping);

            } else if (!topping.isBlank()) {
                System.out.println("Invalid topping: " + topping);
            }
        }
```

## How My UML Diagram Evolved!
**Before**
<img width="1264" height="794" alt="Image 11-28-26 at 8 55 AM" src="https://github.com/user-attachments/assets/2bcf7f71-fa42-416f-9042-4fdea552cce9" />
**After**
<img width="1890" height="1244" alt="Image 11-27-26 at 8 18 AM" src="https://github.com/user-attachments/assets/a3b01539-2ffa-4013-86df-1405f0d6aa01" />


