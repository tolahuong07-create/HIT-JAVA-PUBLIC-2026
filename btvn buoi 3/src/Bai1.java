import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double r = sc.nextDouble();
        double pi = 3.14;

        double chuVi = 2 * pi * r;
        double dienTich = pi * r * r;

        System.out.printf("%.3f %.3f", chuVi, dienTich);
    }
}