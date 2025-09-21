package dev;
import laptop.Laptop;
import laptop.OfficeLaptop;

public class OfficeDev extends LaptopDev{

    @Override
    protected Laptop create(){
        return new OfficeLaptop();
    }

}
