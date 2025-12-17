package Gioi2;

public class TinhToan {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println("Thông tin các hình chữ nhật:");
        System.out.println("Hình 1: " + r1);
        System.out.println("Hình 2: " + r2);
        System.out.println("Hình 3: " + r3);

        Rectangle[] rectangles = {r1, r2, r3};
        double maxArea = r1.getArea();
        for (Rectangle r : rectangles) {
            if (r.getArea() > maxArea) {
                maxArea = r.getArea();
            }
        }

        System.out.println("\nDiện tích lớn nhất: " + String.format("%.2f", maxArea));

        int count = 0;
        System.out.print("Các hình có diện tích lớn nhất:");
        for (int i = 0; i < rectangles.length; i++) {
            if (Math.abs(rectangles[i].getArea() - maxArea) < 0.0001) {
                System.out.print(" Hình " + (i + 1));
                count++;
            }
        }

        if (count > 1) {
            System.out.println("\nCó " + count + " hình có diện tích bằng nhau lớn nhất.");
        } else {
            System.out.println();
        }
    }
}