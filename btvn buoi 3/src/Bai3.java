import java.util.Scanner;
import java.util.Random;
public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int a = rd.nextInt(101);
        int b = rd.nextInt(101);
        int c = rd.nextInt(201);

        System.out.println(a + " + " + b + " = " + c);

        String str = sc.nextLine();

        if(a + b == c){
            if(str.equalsIgnoreCase("phep tinh dung")){
                System.out.println("Ban da tra loi dung");
            }else{
                System.out.println("Ban da tra loi sai");
            }
        }else{
            if(str.equalsIgnoreCase("phep tinh sai")){
                System.out.println("Ban da tra loi dung");
            }else{
                System.out.println("Ban da tra loi sai");
            }
        }

    }

}
