package laptop;

public class BusinessLaptop implements Laptop {

    @Override
    public void laptopType(String type){
        System.out.println("Create laptop for Business: " + type);

    }
}
