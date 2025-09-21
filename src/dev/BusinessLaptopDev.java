package dev;
import laptop.Laptop;
import laptop.BusinessLaptop;

public class BusinessLaptopDev extends LaptopDev{

    @Override
    protected Laptop create(){
        return new BusinessLaptop();
    }

}
