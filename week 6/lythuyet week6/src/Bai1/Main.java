package Bai1;

public class Main {
    public static void main(String[] args) {
        Customer kh = new Customer("Đào Thị Hương", "0974476826", "Nam Định");
        Product sp1 = new Product("H03", "Laptop",20000,10);
        Product sp2 = new Product("H11", "chuot",350,15);
        Product sp3 = new Product("H11", "chuot",350,15);

        Order order = new Order("1234",kh);
        order.addProduct(sp1);
        order.addProduct(sp2);
        order.addProduct(sp3);

        order.printInvoice();

    }
}
