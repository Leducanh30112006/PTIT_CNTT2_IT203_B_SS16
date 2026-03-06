import java.util.Scanner;
import java.time.Year;

public class Bai_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nhập năm sinh: ");
            String input = scanner.nextLine();
            int namSinh = Integer.parseInt(input);
            int tuoi = Year.now().getValue() - namSinh;
            System.out.println("Tuổi của bạn là: " + tuoi);
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Vui lòng nhập số nguyên, không nhập chữ!");
        } finally {
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
            scanner.close();
        }
    }
}