package Bai2;

public class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    public void showInfo(){
    }
    public double getFinalPrice(){
        return price;
    }

    public Product() {
    }
}
