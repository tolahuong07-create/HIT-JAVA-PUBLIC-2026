import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("BAI 1: ");
        Smartphone p1 = new Smartphone("iPhone 17", 35000000, 5);
        Smartphone p2 = new Smartphone("Samsung S24", 18000000, 3);
        Smartphone p3 = new Smartphone("Redmi note 10C", 5000000, 10);

        System.out.println("ID phone 1: " + p1.getId());
        System.out.println("ID phone 2: " + p2.getId());
        System.out.println("ID phone 3: " + p3.getId());
        System.out.println("Tong so dien thoai da tao: " + Smartphone.getTotalPhones());

        System.out.println("BAI 2: ");
        Customer c1 = new Customer("Dao Thi Huong");
        c1.addToCart(p1);
        c1.addToCart(p2);

        ArrayList<Smartphone> externalCart = c1.getCart();
        externalCart.clear();

        System.out.println("So luong sp trong gio hang thuc te: " + c1.getCart().size());

        System.out.println("BAI 3: ");
        Store store = new Store();
        store.addPhoneToStore(p1);
        store.addPhoneToStore(p2);
        store.addPhoneToStore(p3);

        System.out.println("Tim theo id (SP2): " + store.search("SP2").getName());

        ArrayList<Smartphone> priceRangeList = store.search(16000000, 21000000);
        System.out.println("Dien thoai co gia tu 15 den 26 trieu: " + priceRangeList.size());

        ArrayList<Smartphone> nameSearchList = store.search("iPhone", true);
        System.out.println("Dien thoai co ten chua 'iphone':" + nameSearchList.size());

        System.out.println("BAI 4: ");
        Customer c2 = new Customer("Trinh Mai");
        store.sellPhone(c2, "SP1");

        System.out.println("Gia ban dau trong gio cua khach B: " + c2.getCart().get(0).getPrice());

        p1.setPrice(25000000);

        System.out.println("Gia trong gio cua khach B sau khi cua hang doi gia: " + c2.getCart().get(0).getPrice());

        System.out.println("BAI 5: ");
        System.out.println("Thue VAT hien tai: " + (Smartphone.getVatTax() * 100) + "%");
        System.out.println("Tong hoa don cua khach A: " + c1.calculateTotalBill());
        System.out.println("Tong gia tri kho hang: " + store.calculateInventoryValue());

        System.out.println("---> Nha nuoc giam thue vat xuong 8%");
        Smartphone.setVatTax(0.08);

        System.out.println("Tong hoa don moi cua khach A: " + c1.calculateTotalBill());
        System.out.println("Tong gia tri kho hang moi: " + store.calculateInventoryValue());
    }
}