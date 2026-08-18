package Bai2;

import java.util.ArrayList;
import java.util.List;
public class Main2 {

    public class Main {
        public static void main(String[] args) {

            List<Product> products = new ArrayList<>();


            products.add(new Book("B01", "Lap trinh Java", 100000,
                    "Nguyen Van A", 300));
            products.add(new Book("B02", "OOP Java", 150000,
                    "Nguyen Van B", 400));


            products.add(new Electronic("E01", "Laptop", 15000000,
                    24));
            products.add(new Electronic("E02", "Dien thoai", 8000000,
                    12));

            products.add(new Food("F01", "Banh keo", 50000,
                    "20/12/2026"));


            for (Product p : products) {
                p.showInfo();
                System.out.println(p.toString());
            }

            double totalOriginal = 0;
            double totalDiscounted = 0;

            for (Product p : products) {
                totalOriginal += p.price;
                totalDiscounted += p.getDiscountedPrice();
            }

            System.out.println("Tong gia goc: " + totalOriginal);
            System.out.println("Tong gia sau khi tinh discount: " + totalDiscounted);
        }
    }
}
