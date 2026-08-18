import java.util.ArrayList;
public class Customer {
    private String customerName;
    private ArrayList<Smartphone> cart;

    public Customer (String customerName){
        this.customerName= customerName;
        this.cart = new ArrayList<>();
    }

    public String getCustomerName() {
        return customerName;
    }

    public void addToCart(Smartphone phone) {
        if(phone != null) {
            this.cart.add(phone);
        }
    }

    public void removePhone(String id) {
        cart.removeIf(phone -> phone.getId().equalsIgnoreCase(id));
    }

    public void removePhone( int index) {
        if(index >=0 && index < cart.size()) {
            cart.remove(index);
        } else {
            System.out.println("Chi so index khong hop le");
        }
    }

    public ArrayList<Smartphone> getCart() {
        return new ArrayList<>(this.cart);
    }

    public double calculateTotalBill() {
        double total=0;
        for (Smartphone phone : cart) {
            total+= phone.getPrice();
        }
        return total;
    }

}
