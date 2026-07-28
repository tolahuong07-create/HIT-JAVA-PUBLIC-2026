import java.util.Scanner;
public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for(int i =0; i < n; i++){
            a[i] = sc.nextInt();
        }
        int dem =0; //bien dem so luong dinh nui
        int i =0; //bien luu vi tri phan tu hien tai
        for(int x : a){
            //ko xtes ptu đầu và cuối
            if(i > 0 && i < n-1){
                //nếu ptu hiện tại lớn hơn hai ptu bên cạnh
                if(x > a[i-1] && x > a[i+1]){
                    dem++;
                }
            }
            i++;
        }
        System.out.println(dem);
    }
}
