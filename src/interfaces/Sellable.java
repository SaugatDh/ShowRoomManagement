package interfaces;
public interface Sellable{
    double getPrice();
    // double getDiscountedPrice();
    double getDiscountedPrice(double percent);
}