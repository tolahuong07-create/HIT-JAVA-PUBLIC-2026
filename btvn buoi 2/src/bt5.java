import java.util.Scanner;
public class  bt5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập thông tin nhân viên: ");
        String rawInput = sc.nextLine();
        // Loại bỏ khoảng trắng 2 đầu và tách mảng theo dấu "-"
        String[] parts = rawInput.trim().split("-");

        if (parts.length < 4) {
            System.out.println("Thông tin nhập vào không đúng định dạng!");
            return;
        }
        String code = parts[0].trim();
        String rawName = parts[1].trim();
        String rawYear = parts[2].trim();
        String phongBan = parts[3].trim();

        String formattedName = capitalizeName(rawName);

        if (phongBan.toLowerCase().contains("kỹ thuật") || phongBan.toLowerCase().contains("ky thuat")){
            System.out.println("Phân loại: Nhân viên kỹ thuật");
        } else {
            System.out.println("Phân loại: Nhân viên nghiệp vụ");
        }
        int namSinh = Integer.parseInt(rawYear);
        int age = 2026 - namSinh;

        System.out.println("Mã nhân viên: " + code +
                " | Họ và tên: " + formattedName +
                " | Tuổi: " + age +
                " | Bộ phận: " + phongBan);
    }

    public static String capitalizeName(String name) {
        String[] words = name.split("\\s+");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.length() > 0) {
                // Viet hoa chu dau, viet thuong chu sau
                String firstChar = word.substring(0, 1).toUpperCase();
                String remaining = word.substring(1).toLowerCase();

                result += firstChar + remaining;
                if (i < words.length - 1) {
                    result += " "; // Them khoang trang giua cac tu
                }
            }
        }
        return result.trim();
    }
}
