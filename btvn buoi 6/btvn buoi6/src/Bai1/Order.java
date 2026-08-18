package Bai1;

public class Order {
    private String orderId;
    private Customer customer;
    private Product[] items;
    private int count;

    public Order(String orderId, Customer customer, Product[] items, int count) {
        this.orderId = orderId;
        this.customer = customer;

    }

    public Order(int i, Customer kh) {
        this.customer = kh;
        this.items = new Product[10];
        this.count = 0;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }


    public void addProduct(Product p) {

        if (count < items.length) {
            items[count] = p;
            count++;
        }
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].getPrice() * items[i].getQuantity();
        }
        return total;
    }

    public void printInvoice() {
        System.out.println("Khach hang: " + customer.getName());
        System.out.println("SDT: " + customer.getPhone());
        System.out.println("Dia chi: " + customer.getAddress());

        System.out.println("--DANH SACH SAN PHAM--");

        for (int i = 0; i < count; i++) {
            Product p = items[i];
            System.out.println("-" + p.getId() + "-" + p.getName() + "-" + p.getPrice() + "-" + p.getQuantity());
        }
        System.out.println("Tong tien: " + getTotal());
    }
}

