import Interfaces.Price;

import java.util.ArrayList;

public class Order {
    private ArrayList<Price> prices;

    Order(){
        this.prices=new ArrayList<>();
    }
    void addPrice(Price price){
        prices.add(price);
    }

    double getPrice(){
        double sum=0;
        for (Price p:prices){
            sum+=p.getPrice();
        }
        return sum;
    }

    ArrayList<Pizza> getPizzas(){
        ArrayList<Pizza> pizzas=new ArrayList<>();
        for (Price p:prices){
            if(p instanceof Pizza c){
                pizzas.add(c);
            }
        }
        return pizzas;
    }


    ArrayList<Drink> drinks(){
        ArrayList<Drink> drinks= new ArrayList<>();
        for (Price p:prices){
            if(p instanceof Drink d){
                drinks.add(d);
            }
        }
        return drinks;

    }

    ArrayList<GarlicKnots> garlicKnots(){
        ArrayList<GarlicKnots> garlicKnots=new ArrayList<>();
        for(Price p: prices){
            if(p instanceof GarlicKnots g){
                garlicKnots.add(g);
            }
        }
        return garlicKnots;
    }



}
