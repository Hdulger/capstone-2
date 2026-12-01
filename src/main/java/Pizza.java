import Enums.Size;
import Toppings.Meat;
import Toppings.PremiumTopping;
import Toppings.RegularTopping;

import java.util.ArrayList;

public class Pizza {
    private Size size;
    private ArrayList<RegularTopping> regularToppings=new ArrayList<>();
    private ArrayList<PremiumTopping> premiumToppings=new ArrayList<>();
    public final String SIDE="Pepper";
    Boolean side;

    public Pizza(Size size, boolean side){
        this.size=size;
        this.side=side;


    }

    public  void addRegularToppings(RegularTopping regularTopping){
        this.regularToppings.add(regularTopping);
    }
    public double getPrice() {
        double total = switch (size) {
            case SMALL -> 5.00;
            case MEDIUM -> 7;
            case LARGE -> 8.5;

        };

        for (PremiumTopping a : this.premiumToppings) {
            if(a instanceof Meat m)
             total += m.getPrice();
        }
        return total;
    }

}
