import java.util.Scanner;
public class Bai2 {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.print("Nhap chuoi: ");
         String str = sc.nextLine();

         boolean doiXung = true;
         for(int i = 0; i < str.length()/2; i++){
             //i < length()/2 → Chỉ kiểm tra đến giữa chuỗi.
             if(str.charAt(i) != str.charAt(str.length() - 1 - i)){
                 // charAt(i) → Lấy ký tự ở vị trí i.
                 // str.length() → Độ dài chuỗi.
                 // length() - 1 → Vị trí ký tự cuối.
                 // length() - 1 - i → Vị trí ký tự đối xứng bên phải.
                 // Trái: i ↔ Phải: length() - 1 - i

                 doiXung = false;
                 break;
             }
         }
         if (doiXung) {
             System.out.println(str.toUpperCase());
             System.out.println("Chuoi nay doi xung");
         } else {
             System.out.println(str.toLowerCase());
             System.out.println("Chuoi nay khong doi xung");
         }
    }
}
