package Bai1;

public class Car extends Vehicle{
    private boolean luxury;

    public Car(String id, String name, double price, int quantity, Manufacturer manufacturer, boolean luxury) {
        super(id, name, price, quantity, manufacturer);
        this.luxury = luxury;
    }

    public boolean isLuxury() {
        return luxury;
    }

    public void setLuxury(boolean luxury) {
        this.luxury = luxury;
    }
    public double getDiscountPrice(){
        return getPrice();
    }
    public void logLuxury(){
        System.out.print("Tên nhà sản xuất: ");
    }

}
