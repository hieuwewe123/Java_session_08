package Kha2;

public class Book {

    private String title;
    private String author;
    private double price;

    // Constructor nhận tham số trùng tên với thuộc tính
    // Sử dụng this để phân biệt và gán giá trị
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Phương thức in thông tin sách
    public void printInfo() {
        System.out.println("Thông tin sách:");
        System.out.println("Tiêu đề : " + title);
        System.out.println("Tác giả : " + author);
        System.out.printf("Giá     : %.2f VND\n", price);
    }

    public static void main(String[] args) {
        // Tạo ít nhất một đối tượng Book
        Book book1 = new Book("Lập trình Java cơ bản", "Nguyễn Văn A", 150000);
        Book book2 = new Book("Clean Code", "Robert C. Martin", 320000);
        Book book3 = new Book("Thiết kế mẫu (Design Patterns)", "Erich Gamma", 450000);

        // In thông tin các cuốn sách
        System.out.println("=== DANH SÁCH SÁCH ===");
        book1.printInfo();
        System.out.println();
        book2.printInfo();
        System.out.println();
        book3.printInfo();
    }
}