package Kha1;

public class Student {

    private int id;
    private String name;
    private int age;

    // Constructor nhận tất cả các tham số
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Phương thức in thông tin sinh viên
    public void printInfo() {
        System.out.println("Thông tin sinh viên:");
        System.out.println("ID   : " + id);
        System.out.println("Tên  : " + name);
        System.out.println("Tuổi : " + age);
    }

    public static void main(String[] args) {
        // Tạo ít nhất một đối tượng Student
        Student sv1 = new Student(1001, "Nguyễn Văn An", 20);
        Student sv2 = new Student(1002, "Trần Thị Bình", 19);
        Student sv3 = new Student(1003, "Lê Văn Cường", 21);

        // In thông tin các sinh viên
        sv1.printInfo();
        System.out.println();
        sv2.printInfo();
        System.out.println();
        sv3.printInfo();
    }
}