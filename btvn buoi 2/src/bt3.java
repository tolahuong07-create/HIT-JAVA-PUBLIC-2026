import java.util.Scanner;
public class bt3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        while(true) { //Yeu cau nhap lai den khi dung
            System.out.print("Nhap mat khau: ");
            String password = sc.nextLine();

            String cleanedPassword = password.trim(); //bo khoang trang hai dau
            int length = cleanedPassword.length();   // lay do dai chuoi

            boolean hasDigit = false; // chua tim thay chu so
            boolean hasUpper = false; // chua tim thay chu in hoa

            for (int i = 0; i < length; i++) {
                char c = cleanedPassword.charAt(i); // lay ki tu o vi tri i
                if (c >= '0' && c <= '9') { // ktra xem ki tu hien tai co phai so ko
                    hasDigit = true;
                }
                if (c >= 'A' && c <= 'Z') { // ktra xem ki tu hien tai co ph chu in hoa ko
                    hasUpper = true;
                }
            }
            // kiem tra dieu kien
            if (length >= 8 && hasDigit && hasUpper) {
                System.out.println("Mat khau hop le!");
            } else {
                System.out.println("Mat khau khong hop le, vui long nhap lai!");
            }
        }
    }
}
