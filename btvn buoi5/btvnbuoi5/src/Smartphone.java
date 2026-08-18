
public class Smartphone {
    private static int totalPhones=0;
    public static double vatTax= 0.10;
    private String id;
    private String name;
    private double price;
    private int stock;

    public void setPrice(double price) {
        if(price<=0) {
            System.out.println("Gia khong duoc am! " + this.name);
            this.price=0;
        } else{
            this.price =price;
        }
    }

    public void setStock(int stock) {
        if(stock<0) {
            System.out.println("So luong khong duoc am! " + this.name);
            this.stock=0;
        } else if (stock ==0){
            System.out.println("San pham "+ this.name + " da het hang");
            this.stock=0;
        } else {
            this.stock=stock;
        }
    }

    public Smartphone ( String name, double price, int stock) {
        this.name= name;

        setPrice(price);
        setStock(stock);

        totalPhones++;

        this.id="SP" + totalPhones;
    }

    public static int getTotalPhones(){
        return totalPhones;
    }

    public static double getVatTax() {
        return vatTax;
    }

    public static void setVatTax(double vatTax) {
        Smartphone.vatTax = vatTax;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public double getFinalPrice() {
        return price + (price * vatTax);
    }
}
