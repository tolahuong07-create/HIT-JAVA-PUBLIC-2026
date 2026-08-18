import java.util.ArrayList;
public class Store {
    private ArrayList<Smartphone> inventory;

    public Store() {
        this.inventory= new ArrayList<>();
    }

    public void addPhoneToStore(Smartphone phone) {
        if(phone != null) {
            this.inventory.add(phone);
        }
    }

    public Smartphone search (String id) {
        for (Smartphone phone : inventory) {
            if (phone.getId().equalsIgnoreCase(id)) {
                return phone;
            }
        }
        return null;
    }

    public ArrayList<Smartphone> search(double minPrice, double maxPrice) {
        ArrayList<Smartphone> result = new ArrayList<>();
        for(Smartphone phone : inventory) {
            if(phone.getPrice()>= minPrice && phone.getPrice()<= maxPrice) {
                result.add(phone);
            }
        }
        return result;
    }

    public ArrayList<Smartphone> search(String keywork, boolean isSearchByName) {
        ArrayList<Smartphone> result = new ArrayList<>();
        if(isSearchByName) {
            for(Smartphone phone: inventory) {
                if(phone.getName().toLowerCase().contains(keywork.toLowerCase())) {
                    result.add(phone);
                }
            }
        }
        return result;

    }

    public void sellPhone(Customer customer, String phoneID) {
        Smartphone smartphone = search(phoneID);
        if (smartphone != null && smartphone.getStock() > 0) {
            smartphone.setStock(smartphone.getStock() - 1);
            customer.addToCart(smartphone);
            System.out.println("Giao dich thanh cong : Da ban san pham: " + smartphone.getName() + " cho " + customer.getCustomerName());
        } else {
            System.out.println("Giao dich khong thanh cong");
        }
    }

    public double calculateInventoryValue(){
        double totalValue=0;
        for (Smartphone phone : inventory) {
            totalValue+=phone.getFinalPrice() *phone.getStock();
        }
        return totalValue;
    }

}

