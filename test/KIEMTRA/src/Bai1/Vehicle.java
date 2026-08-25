package Bai1;

public class Vehicle {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private Manufacturer manufacturer;

    public Vehicle(String id, String name, double price, int quantity, Manufacturer manufacturer) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.manufacturer = manufacturer;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
    public double getDiscountPrice(){
        return price * 0.5;
    }
    public void displayInfo(){
        System.out.print("Mã phương tiện" + id
                + "Tên phương tiện: " + name
                + "giá gốc: " + price
                + "số lượng: " + quantity);
    }
}
