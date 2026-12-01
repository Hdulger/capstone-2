package Toppings;

import Enums.CheeseChoice;
import Enums.Size;

public class Cheese extends PremiumTopping {
    private CheeseChoice cheeseType;
    private boolean extra;
    Size size;

    public Cheese(CheeseChoice cheeseType, boolean extra, Size size) {
        super(extra, size);
        this.cheeseType = cheeseType;
    }

    @Override
    public boolean isExtra() {
        return true;
    }


    @Override
    public double getPrice() {
        double price=switch (size){
            case SMALL -> .75;
            case MEDIUM -> 1.5;
            case LARGE -> 2.25;
        };
        if(isExtra){
            if(size==Size.SMALL){
                price+=30;
            } else if (size==Size.MEDIUM) {
                price += 60;
            }else {
                price+=90;}

            }
        return price;
        }


    }

