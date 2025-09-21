package dev;
import laptop.Laptop;
import laptop.GamingLaptop;

public abstract class GamingLaptopDev extends LaptopDev{

    @Override
    protected Laptop create(){
        return new GamingLaptop();
    }

}
