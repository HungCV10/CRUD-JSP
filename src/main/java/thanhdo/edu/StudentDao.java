package thanhdo.edu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    // 1. HIỂN THỊ DANH SÁCH SINH VIÊN
    public List<Student> findAll() throws SQLException {

        List<Student> list = new ArrayList<>();

        // Câu lệnh lấy tất cả sinh viên
        String sql = "SELECT id, full_name, email FROM students ORDER BY id";

        // Mở kết nối đến MySQL
        try (Connection c = DbUtil.open();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Duyệt từng dòng dữ liệu
            while (rs.next()) {

                // Tạo đối tượng Student từ dữ liệu trong database
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email")
                );

                // Thêm sinh viên vào danh sách
                list.add(student);
            }
        }

        return list;
    }

    // 2. TÌM SINH VIÊN THEO ID
    // Dùng để lấy thông tin sinh viên trước khi sửa
    public Student findById(int id) throws SQLException {

        String sql = "SELECT id, full_name, email "
                   + "FROM students WHERE id = ?";

        try (Connection c = DbUtil.open();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // Gán giá trị ID vào dấu ?
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("full_name"),
                            rs.getString("email")
                    );
                }
            }
        }

        // Không tìm thấy sinh viên
        return null;
    }

    // 3. THÊM SINH VIÊN
    public void insert(String fullName, String email)
            throws SQLException {

        String sql = "INSERT INTO students(full_name, email) "
                   + "VALUES (?, ?)";

        try (Connection c = DbUtil.open();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // Gán dữ liệu vào câu lệnh SQL
            ps.setString(1, fullName);
            ps.setString(2, email);

            // Thực hiện thêm dữ liệu
            ps.executeUpdate();
        }
    }

    // 4. SỬA THÔNG TIN SINH VIÊN
    public void update(int id, String fullName, String email)
            throws SQLException {

        String sql = "UPDATE students "
                   + "SET full_name = ?, email = ? "
                   + "WHERE id = ?";

        try (Connection c = DbUtil.open();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // Gán thông tin mới
            ps.setString(1, fullName);
            ps.setString(2, email);

            // ID của sinh viên cần sửa
            ps.setInt(3, id);

            // Thực hiện cập nhật
            ps.executeUpdate();
        }
    }

    // 5. XÓA SINH VIÊN
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection c = DbUtil.open();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // Gán ID sinh viên cần xóa
            ps.setInt(1, id);

            // Thực hiện xóa
            ps.executeUpdate();
        }
    }
}