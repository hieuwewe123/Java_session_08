package XuatSac2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyKho {
    private static List<Product> productList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = readInt("Lựa chọn của bạn: ");

            switch (choice) {
                case 1:
                    themSanPham();
                    break;
                case 2:
                    inDanhSach();
                    break;
                case 3:
                    timTheoKhoangGia();
                    break;
                case 4:
                    thongKe();
                    break;
                case 0:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
            System.out.println("Nhấn Enter để tiếp tục...");
            sc.nextLine();
        }
    }

    private static void showMenu() {
        System.out.println("===== MENU SẢN PHẨM =====");
        System.out.println("1. Thêm sản phẩm mới");
        System.out.println("2. In danh sách sản phẩm");
        System.out.println("3. Tìm sản phẩm theo khoảng giá");
        System.out.println("4. Thống kê số sản phẩm đã tạo");
        System.out.println("0. Thoát");
    }

    private static void themSanPham() {
        System.out.println("\n--- Thêm sản phẩm mới ---");
        Product p = new Product();
        p.input();
        productList.add(p);
        System.out.println("Thêm sản phẩm thành công!");
    }

    private static void inDanhSach() {
        System.out.println("\n--- Danh sách sản phẩm ---");
        if (productList.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào trong kho.");
            return;
        }
        for (Product p : productList) {
            p.print();
        }
    }

    private static void timTheoKhoangGia() {
        System.out.println("\n--- Tìm sản phẩm theo khoảng giá ---");
        double min = readDouble("Nhập giá tối thiểu: ");
        double max = readDouble("Nhập giá tối đa: ");

        System.out.printf("Các sản phẩm có giá từ %.2f đến %.2f:\n", min, max);
        boolean found = false;
        for (Product p : productList) {
            if (p.getPrice() >= min && p.getPrice() <= max) {
                p.print();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm nào trong khoảng giá này.");
        }
    }

    private static void thongKe() {
        System.out.println("\n--- Thống kê ---");
        System.out.println("Tổng số sản phẩm đã tạo: " + Product.getTotalProducts());
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Vui lòng nhập số nguyên: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Vui lòng nhập số: ");
            sc.next();
        }
        double value = sc.nextDouble();
        sc.nextLine();
        return value;
    }
}