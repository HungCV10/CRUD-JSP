package thanhdo.edu;

public class Student {

    private final int id;
    private final String fullName;
    private final String email;

    // Constructor khởi tạo đối tượng Student
    public Student(int id, String fullName, String email) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    // Lấy mã sinh viên
    public int getId() {
        return id;
    }

    // Lấy họ tên sinh viên
    public String getFullName() {
        return fullName;
    }

    // Lấy email sinh viên
    public String getEmail() {
        return email;
    }
}
