import Enums.Size;
import Toppings.Cheese;
import Toppings.Meat;
import Toppings.RegularTopping;

import java.util.ArrayList;

public class Pizza {
    private Size size;
    private ArrayList<RegularTopping> regularToppings=new ArrayList<>();
    private ArrayList<Cheese> cheese=new ArrayList<>();
    private ArrayList<Meat> meats=new ArrayList<>();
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
        for (Meat a : this.meats) {
            total += a.getPrice();
        }
        return total;
    }

}
