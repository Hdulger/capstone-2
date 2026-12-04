import Enums.*;
import Interfaces.Price;
import Toppings.*;

import java.util.ArrayList;
import java.util.HashSet;

public class Pizza implements Price {
    private Size size;
    HashSet<RegularTopping> hashSet = new HashSet<>();
    private Sauce sauce;
    private ArrayList<PremiumTopping> premiumToppings = new ArrayList<>();
    private Crust crust;
    private HashSet<Side> side = new HashSet<>();


    public void setSide(HashSet<Side> side) {
        this.side = side;
    }

    public Pizza(Crust crust, Size size) {
        this.crust = crust;
        this.size = size;
    }

    public void addCrust(Crust crust) {
        this.crust = crust;
    }

    public void addRegularToppings(RegularTopping regularTopping) {
        this.hashSet.add(regularTopping);// (!ArrayList), bc it duplicates the toppings. We need to avoid duplication.
    }

    public void addSauce(Sauce sauce) {
        this.sauce = sauce;
    }

    public void addPremiumToppings(PremiumTopping premiumTopping) {
        this.premiumToppings.add(premiumTopping);
    }

    public double getPrice() {
        double total = switch (size) {
            case SMALL -> 8.00;
            case MEDIUM -> 12;
            case LARGE -> 16.5;
        };

        for (PremiumTopping a : this.premiumToppings) {
            if (a instanceof Meat m)
                total += m.getPrice();
            if (a instanceof Cheese c)
                total += c.getPrice();
        }
        return total;
    }

}
