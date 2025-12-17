package Gioi1;

import java.util.Scanner;

public class CurrencyConverter {

    private static double rate = 0.0; // Tỉ giá VND -> USD

    // Đặt tỉ giá mới, kiểm tra hợp lệ
    public static void setRate(double r) {
        if (r <= 0) {
            System.out.println("Lỗi: Tỉ giá phải lớn hơn 0. Không thay đổi tỉ giá.");
            return;
        }
        rate = r;
        System.out.printf("Đã cập nhật tỉ giá: 1 USD = %, .0f VND\n", rate);
    }

    // Lấy tỉ giá hiện hành
    public static double getRate() {
        return rate;
    }

    // Chuyển đổi VND (int) sang USD (double)
    public static double toUSD(int vnd) {
        if (vnd < 0) {
            System.out.println("Lỗi: Số tiền VND không được âm.");
            return 0.0;
        }
        if (rate <= 0) {
            System.out.println("Lỗi: Chưa thiết lập tỉ giá hợp lệ.");
            return 0.0;
        }
        return vnd / rate;
    }

    // Định dạng USD đẹp (2 chữ số thập phân, dấu phẩy hàng nghìn)
    public static String formatUSD(double usd) {
        return String.format("$%,.2f", usd);
    }

    // Chuyển đổi và in kết quả trực tiếp
    public static void convertAndPrint(int vnd) {
        double usd = toUSD(vnd);
        if (usd > 0 || vnd == 0) { // vnd = 0 thì vẫn in được $0.00
            System.out.printf("%,d VND = %s USD\n", vnd, formatUSD(usd));
        }
    }

    // Chương trình kiểm thử
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CHƯƠNG TRÌNH QUY ĐỔI TIỀN TỆ VND → USD ===");

        // Đặt tỉ giá ban đầu
        setRate(26000);

        while (true) {
            System.out.print("\nNhập số tiền VND (nhập số âm để thoát): ");
            int vnd = sc.nextInt();

            if (vnd < 0) {
                System.out.println("Thoát chương trình. Tạm biệt!");
                break;
            }

            convertAndPrint(vnd);

            // Cho phép thay đổi tỉ giá
            System.out.print("Nhập tỉ giá mới (VND/USD) hoặc 0 để giữ nguyên: ");
            double newRate = sc.nextDouble();
            if (newRate > 0) {
                setRate(newRate);
                // Đổi lại lần nữa với tỉ giá mới
                convertAndPrint(vnd);
            }
        }

        sc.close();
    }
}