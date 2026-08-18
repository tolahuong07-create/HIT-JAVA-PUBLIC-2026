package Bai3;
import java.util.ArrayList;
import java.util.List;

public class Main3 {
    public static void main(String[] args) {

        Address address1 = new Address("123 Tây Hồ", "Ha Noi", "100000");
        Address address2 = new Address("75 Phú Diễn", "Ha Noi", "100001");
        Address address3 = new Address("18 Phú Cường", "Ha Nam", "180000");

        List<Account> accounts = new ArrayList<>();

        accounts.add(new NormalAccount("user1", "user1@gmail.com", address1));
        accounts.add(new VipAccount("user2", "user2@gmail.com", address2, 500));
        accounts.add(new VipAccount("user3", "user3@gmail.com", address3, 1200));

        double orderPrice = 2000000;
        for (Account account : accounts) {
            double discount = account.getDiscount();
            double money = orderPrice * (1 - discount / 100);

            System.out.println(account);
            System.out.println("Muc giam gia: " + discount + "%");
            System.out.println("Tong tien phai tra: " + money);
            System.out.println("-------------------------");
        }
    }
}

