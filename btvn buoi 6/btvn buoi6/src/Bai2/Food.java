package Bai2;

public class Food extends Product {
    private String expiryDate;

    public Food(String id, String name, double price, String expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }

    @Override
    public double getDiscountedPrice() {
        return price * 0.80;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("[Thuc pham] Han su dung: " + expiryDate);
    }

    @Override
    public String toString() {
        return "Food{" +
                "expiryDate='" + expiryDate + '\'' +
                ", id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
