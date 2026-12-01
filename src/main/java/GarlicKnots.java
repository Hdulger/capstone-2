import Interfaces.Price;

public class GarlicKnots implements Price {

     final static double PRICE=1.50;

     public String getName(){
         return "Garlic Knots";
     }

    public  double getPrice() {
        return PRICE;
    }
}
