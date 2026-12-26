package model;
public class Car extends Vehicle {
    private static int count = 0;
    
    public Car(String model,double price){
        super(model,price);
        count++;
    }
    public static int getCount(){
        return count;
    }
    @Override
    public void start(){
        System.out.println(getModel()+" : Engine started!");
    }
    
    @Override
    public double getDiscountedPrice(double percent){
        return getPrice()-(getPrice() * percent/100);
    }

    @Override
    public String toString() {
        return getModel() + " costs $" + getPrice() + ".";
    }
}
