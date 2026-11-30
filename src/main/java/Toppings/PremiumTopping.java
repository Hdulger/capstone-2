package Toppings;

public abstract class PremiumTopping implements Toppings {
    boolean isExtra;

    public boolean isExtra() {
        return isExtra;
    }

    public void setExtra(boolean extra) {
        isExtra = extra;
    }


}


