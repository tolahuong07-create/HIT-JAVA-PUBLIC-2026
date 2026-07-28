import java.util.Scanner;
public class Bai4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        //điều_kiện ? giá_trị_đúng : giá_trị_sai
        // ?=if , : = else
        System.out.print( A > B ?  (B > C ? B : (A > C ? C : A)) : (A > C ? A : (B > C ? C : B)));

//        if (A > B) {
//            if (B > C) {
//                System.out.println(B);
//            } else {
//                if (A > C) {
//                    System.out.println(C);
//                } else {
//                    System.out.println(A);
//                }
//            }
//        } else {
//            if (A > C) {
//                System.out.println(A);
//            } else {
//                if (B > C) {
//                    System.out.println(C);
//                } else {
//                    System.out.println(B);
//                }
//            }
//        }
    }
}
