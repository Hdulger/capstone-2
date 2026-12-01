package Toppings;

import Enums.MeatChoice;
import Enums.Size;

public class Meat extends PremiumTopping {
    private MeatChoice meatChoice;


    public Meat(MeatChoice meatChoice, boolean extra, Size size) {
        super(extra, size);
        this.meatChoice = meatChoice;
    }

    public MeatChoice getMeatChoice() {
        return meatChoice;
    }

    @Override
    public boolean isExtra() {
        return true;
    }


    @Override
    public double getPrice() {
        double price =switch (size){
            case SMALL -> 1.00;
            case MEDIUM ->2.00;
            case LARGE -> 3.00;
        };
        if (isExtra()){
            if (size==Size.SMALL) {
                price += .50;
            } else if (size==Size.MEDIUM) {
                price += 1.00;
            }else {
                price+=1.50;
            }
            }
        return price;
    }

}


