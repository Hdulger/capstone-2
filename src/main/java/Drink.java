import Enums.Flavor;
import Interfaces.Price;
import Enums.Size;

public class Drink implements Price {
    private Size size;
    private Flavor flavor;

    public Flavor getFlavor() {
        return flavor;
    }

    public Drink(Flavor flavor, Size size) {
        this.flavor = flavor;
        this.size = size;
    }

    @Override
    public double getPrice() {
        double price = 0;
        switch (size) {
            case SMALL -> price = 2.00;
            case MEDIUM -> price = 2.50;
            case LARGE -> price = 3.00;
        }
        return price;
    }
}
