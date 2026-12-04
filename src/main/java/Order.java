import Interfaces.Price;

import java.util.ArrayList;

public class Order {
    private ArrayList<Price> items;

    Order() {
        this.items = new ArrayList<>();
    }

    void addItem(Price item) {
        items.add(item);
    }

    public double getPrice() {
        double sum = 0;
        for (Price p : items) {
            sum += p.getPrice();
        }
        return sum;
    }

    ArrayList<Pizza> getPizzas() {
        ArrayList<Pizza> pizzas = new ArrayList<>();
        for (Price p : items) {
            if (p instanceof Pizza c) {
                pizzas.add(c);
            }
        }
        return pizzas;
    }


    ArrayList<Drink> getDrinks() {
        ArrayList<Drink> drinks = new ArrayList<>();
        for (Price p : items) {
            if (p instanceof Drink d) {
                drinks.add(d);
            }
        }
        return drinks;

    }

    ArrayList<GarlicKnots> getGarlicKnots() {
        ArrayList<GarlicKnots> garlicKnots = new ArrayList<>();
        for (Price p : items) {
            if (p instanceof GarlicKnots g) {
                garlicKnots.add(g);
            }
        }
        return garlicKnots;
    }


}
