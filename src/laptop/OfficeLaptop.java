package laptop;

public class OfficeLaptop implements Laptop{

    @Override
    public void laptopType(String type){
        System.out.println("Create laptop for Office: " + type);

    }
}
