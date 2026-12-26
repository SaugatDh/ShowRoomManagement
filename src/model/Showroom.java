package model;
public class Showroom {
    private String name;
    private String address;
    private String managerName;
    
    @Override public String toString(){
            return "Showroom: " + this.name + " | Address: " + this.address + " | Manager: " + this.managerName;
    }
    public void setData(String name,String address, String managerName){
        this.name=name;
        this.address = address;
        this.managerName= managerName;
    }

    // void display(){
    //     System.out.println("Showroom: " + this.name + " | Address: " + this.address + " | Manager: " + this.managerName);
    // }
}
