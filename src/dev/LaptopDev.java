package dev;
import laptop.Laptop;

public abstract class LaptopDev {

    protected abstract Laptop create();

    public void laptopType(String type){
        Laptop laptop = create();
        laptop.laptopType(type);

    }

}
