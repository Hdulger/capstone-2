import Price.Price;
import Toppings.Size;

public class Drink implements Price {
    private Size size;
    private String name;

    public String getName() {
        return name;
    }



    public Drink(String name, Size size) {
        this.name=name;
        this.size = size;
    }

    @Override
    public  double getPrice() {
        double price=0;
        switch (size){
            case SMALL -> price=2.00;
            case MEDIUM -> price=2.50;
            case LARGE -> price=3.00;
        }
        return price;
    }




}
