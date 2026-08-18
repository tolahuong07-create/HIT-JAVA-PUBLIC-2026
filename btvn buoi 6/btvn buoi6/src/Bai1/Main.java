package Bai1;

public class Main {
    public static void main(String[] args) {
        Customer kh = new Customer("Nguyễn Văn A","0987654321","123 Lê Lợi,TPHCM");

        Order order = new Order(1, kh);

        Product p1 = new Product("H03", "Laptop", 1500, 1);
        Product p2 = new Product("H11", "Chuot", 300, 2);
        Product p3 = new Product("H07", "Ban phim", 500, 1);

        order.addProduct(p1);
        order.addProduct(p2);
        order.addProduct(p3);

        order.printInvoice();
    }
}