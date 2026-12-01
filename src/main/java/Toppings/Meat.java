package Toppings;

import Enums.MeatChoice;

public class Meat extends PremiumTopping {
    private MeatChoice meatChoice;
    private boolean extra;


    public Meat(MeatChoice meatChoice, boolean extra) {
        this.meatChoice = meatChoice;
        this.extra=extra;
    }
    public MeatChoice getMeatChoice() {
        return meatChoice;
    }

    @Override
    public boolean isExtra() {
        return extra;
    }


    @Override
    public void addToppings() {

    }

    @Override
    public double getPrice() {
        return 0;
    }
}
