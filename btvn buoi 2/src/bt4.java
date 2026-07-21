import java.util.Scanner;
public class bt4 {
    public static double timMax(double[] a){
        double max = a[0];
        for(int i = 1; i < a.length; i++){
            if(a[i] > max){
                max = a[i];
            }
        }
        return max;
    }
    public static double tinhTrungBinh(double[] a){
        double sum = 0;
        for(int i =0; i < a.length; i++){
            sum += a[i];
        }
        return sum/a.length;
    }
    public static int soSinhVienTruot(double[] a){
        int d = 0;
        for(double score : a){ //score chỉ là một biến lap cua for-each, nó nhận giá trị từ từng phần tử của mảng.
            if(score < 5){
                d++;
            }
        }
        return d;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong hoc sinh: ");
        int n = Integer.parseInt(sc.nextLine());
        double[] scores = new double[n]; // khai bao mang
        for(int i = 0; i < n; i++){
            System.out.print("Nhap diem hoc sinh thu " + (i+1) + ": ");
            scores[i] = Double.parseDouble(sc.nextLine());
        }
        System.out.println("Điểm cao nhất: " + timMax(scores));
        System.out.printf("Điểm trung bình lớp: %.2f%n", tinhTrungBinh(scores));
        System.out.print("Số học sinh dưới trung bình: "+ soSinhVienTruot(scores));
    }
}
