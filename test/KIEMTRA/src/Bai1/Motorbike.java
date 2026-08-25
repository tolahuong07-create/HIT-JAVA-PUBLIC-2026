package Bai1;

public class Motorbike extends Vehicle {
    public Motorbike(String id, String name, double price, int quantity, Manufacturer manufacturer) {
        super(id, name, price, quantity, manufacturer);
    }
    public double getDiscountPrice(){
        return getPrice() * 0.9;
    }
}
