package XuatSac2;

import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;

    private static int AUTO_ID = 1;

    private final String WAREHOUSE_CODE = "KHO-01";

    private static Scanner sc = new Scanner(System.in);

    public Product() {
        this.id = AUTO_ID;
        AUTO_ID++;
    }

    public Product(String name, double price) {
        this.id = AUTO_ID;
        AUTO_ID++;
        this.name = name;
        this.price = price;
    }

    public void input() {
        System.out.print("Nhập tên sản phẩm: ");
        this.name = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        while (!sc.hasNextDouble()) {
            System.out.print("Giá phải là số, nhập lại: ");
            sc.next();
        }
        this.price = sc.nextDouble();
        sc.nextLine();
    }

    public void print() {
        System.out.printf("ID: %d | Mã kho: %s | Tên: %s | Giá: %.2f VND\n",
                id, WAREHOUSE_CODE, name, price);
    }

    public double getPrice() {
        return price;
    }

    public static int getTotalProducts() {
        return AUTO_ID - 1;
    }
}