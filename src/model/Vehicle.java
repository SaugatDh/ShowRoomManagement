package model;

import interfaces.Sellable;
public abstract class Vehicle implements Sellable{
    private String model;
    private double price;
    
    public Vehicle(String model,double price){
        this.model=model;
        setPrice(price);
    }
    public String getModel(){return model;}
    public double getPrice(){return price;}
    public void setPrice(double price){
        if (price>0){
            this.price=price;
        } else{
            System.out.println("Price must be positive");
        }
    }
    public abstract void start();
}