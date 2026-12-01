import Enums.Crust;
import Enums.Size;
import Interfaces.Price;
import Toppings.*;
import java.util.ArrayList;

public class Pizza implements Price {
    private Size size;
    private ArrayList<RegularTopping> regularToppings=new ArrayList<>();
    private ArrayList<Sauce>
            sauce =new ArrayList<>();
    private ArrayList<PremiumTopping> premiumToppings=new ArrayList<>();
    private Crust crust;
    public final String SIDE="Red Pepper";
    Boolean side;

    public Pizza(Crust crust, Size size, boolean side){
        this.crust=crust;
        this.size=size;
        this.side=side;


    }
    public void addCrust(Crust crust){
        this.crust=crust;
    }
    public  void addRegularToppings(RegularTopping regularTopping){
        this.regularToppings.add(regularTopping);
    }
    public void addSauce(Sauce sauce) {
        this.sauce.add(sauce);
    }
    public void  addPremiumToppings(PremiumTopping premiumTopping){
        this.premiumToppings.add(premiumTopping);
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
            if(a instanceof Cheese c)
                total+=c.getPrice();
        }
        return total;
    }

}
