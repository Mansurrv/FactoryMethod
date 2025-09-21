import dev.LaptopDev;
import dev.BusinessLaptopDev;
import dev.OfficeDev;
import dev.GamingLaptopDev;
import laptop.Laptop;

public class Main {

    public static void main(String[] args){
        LaptopDev forBusiness = new BusinessLaptopDev();
        LaptopDev forOffice = new OfficeDev();
        LaptopDev forGaming = new GamingLaptopDev() {
            @Override
            protected Laptop create() {
                return super.create();
            }
        };

        forBusiness.laptopType("Laptop for Business was successfully created!");
        forOffice.laptopType("Laptop for Office was successfully created!");
        forGaming.laptopType("Laptop for Gaming was successfully created!");
    }

}
