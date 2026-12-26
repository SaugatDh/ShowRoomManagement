package model;
public class Bike extends Vehicle {
    public Bike(String model,double price){
        super(model,price);
    }
    @Override
    public String toString(){
        return "Bike: "+getModel()+" costs $"+getPrice()+".";
    }
    @Override
public void start() {
    System.out.println(getModel() + " : Kick/self start!");
}
    @Override
    public double getDiscountedPrice(double percent){
        return getPrice()-(getPrice() * percent/100);
    }

}