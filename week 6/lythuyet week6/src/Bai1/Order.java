package Bai1;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private Customer customer;
    private ArrayList<Product> products;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }
    public void addProduct(Product p){
        products.add(p);
    }
    public double getTotal(){
        double total = 0;
        for(Product p : products){
            total += p.getPrice()* p.getQuantity();
        }
        return total;
    }
    public void printInvoice(){
        System.out.println("Tên khách hàng: " + customer.getName() + "SDT: " + customer.getPhone() + "Địa chỉ: " + customer.getAddress());
        System.out.println("--Danh sách sản phẩm--");
        for(Product p: products) {
            System.out.println("-" + p.getId() + "-" + p.getName() + "-" + p.getPrice() + "-" + p.getQuantity());
        }
        System.out.println("Tổng số tiền: " + getTotal());
    }
}
