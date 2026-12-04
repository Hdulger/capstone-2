package Toppings;

import Enums.Size;

public abstract class PremiumTopping implements Interfaces.Toppings {

    boolean isExtra;
    Size size;

    public PremiumTopping(boolean isExtra, Size size) {
        this.isExtra = isExtra;
        this.size = size;
    }

    public boolean isExtra() {
        return isExtra;
    }


}


