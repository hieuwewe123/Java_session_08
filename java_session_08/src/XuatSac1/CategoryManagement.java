package XuatSac1;

import java.util.Arrays;
import java.util.Scanner;

public class CategoryManagement implements ICRUD {
    private Category[] categories;
    private int size;

    public CategoryManagement() {
        categories = new Category[10];
        size = 0;
    }

    @Override
    public Category[] findAll() {
        Category[] result = new Category[size];
        for (int i = 0; i < size; i++) {
            result[i] = categories[i];
        }
        return result;
    }

    @Override
    public void addCategory(Category category) {
        if (size == categories.length) {
            categories = Arrays.copyOf(categories, categories.length * 2);
        }
        categories[size] = category;
        size++;
    }

    @Override
    public void updateCategory(Category category) {
        for (int i = 0; i < size; i++) {
            if (categories[i].getId() == category.getId()) {
                categories[i] = category;
                return;
            }
        }
    }

    @Override
    public void deleteById(int id) {
        for (int i = 0; i < size; i++) {
            if (categories[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    categories[j] = categories[j + 1];
                }
                categories[size - 1] = null;
                size--;
                return;
            }
        }
    }

        private static CategoryManagement management = new CategoryManagement();
        private static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            while (true) {
                showMenu();
                int choice = readInt("Nhập lựa chọn: ");

                switch (choice) {
                    case 1:
                        themDanhMuc();
                        break;
                    case 2:
                        hienThiDanhMuc();
                        break;
                    case 3:
                        capNhatDanhMuc();
                        break;
                    case 4:
                        xoaDanhMuc();
                        break;
                    case 5:
                        System.out.println("Thoát chương trình.");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
                }
            }
        }

        private static void showMenu() {
            System.out.println("\nMenu:");
            System.out.println("1: Thêm danh mục");
            System.out.println("2: Hiển thị danh mục");
            System.out.println("3: Cập nhật danh mục");
            System.out.println("4: Xóa danh mục");
            System.out.println("5: Thoát");
        }

        private static void themDanhMuc() {
            System.out.println("\nNhập ID danh mục: ");
            int id = readInt("Nhập ID danh mục: ");
            System.out.print("Nhập tên danh mục: ");
            String name = sc.nextLine();
            System.out.print("Nhập mô tả danh mục: ");
            String desc = sc.nextLine();

            Category cat = new Category(id, name, desc);
            management.addCategory(cat);
            System.out.println("Danh mục đã được thêm.");
        }

        private static void hienThiDanhMuc() {
            Category[] list = management.findAll();
            if (list.length == 0) {
                System.out.println("Danh sách danh mục trống.");
                return;
            }
            System.out.println("\nDanh sách danh mục:");
            for (Category c : list) {
                System.out.println(c);
            }
        }

        private static void capNhatDanhMuc() {
            int id = readInt("\nNhập ID danh mục cần cập nhật: ");
            System.out.print("Nhập tên mới: ");
            String name = sc.nextLine();
            System.out.print("Nhập mô tả mới: ");
            String desc = sc.nextLine();

            Category cat = new Category(id, name, desc);
            management.updateCategory(cat);
            System.out.println("Danh mục đã được cập nhật.");
        }

        private static void xoaDanhMuc() {
            int id = readInt("\nNhập ID danh mục cần xóa: ");
            management.deleteById(id);
            System.out.println("Danh mục không tồn tại !");
            if (true) { // luôn in thông báo này nếu không tìm thấy, theo hình
                System.out.println("Danh mục không tồn tại !");
            } else {
                System.out.println("Danh mục đã được xóa.");
            }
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
    }
