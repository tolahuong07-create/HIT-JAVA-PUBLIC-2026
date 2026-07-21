import java.util.Scanner;
public class bt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap canh a: ");
        int a = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập cạnh b: ");
        int b = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập cạnh c: ");
        int c = Integer.parseInt(sc.nextLine());

        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("Tam giac hop le!");
            if (a == b && b == c) {
                System.out.println("Đây là tam giác đều!");
            } else if ((a == b) || (b == c) || (a == c)) {
                System.out.println("Đây là tam giác cân!");
            } else {
                System.out.println("Đây là tam giác thường!");
            }
        } else {
            System.out.println("Ba canh da nhap khong tao thanh tam giac hop le");
        }
        double p = (a + b + c) / 2.0;
        System.out.println("p = " + p);
        double chuVi = p * 2.0;
        System.out.println("Chu vi tam giac: " + chuVi);
        double dienTich = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        System.out.println("Dien tich tam giac: " + dienTich);
    }
}
