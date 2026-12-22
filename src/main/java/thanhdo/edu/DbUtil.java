package thanhdo.edu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DbUtil {

    private DbUtil() {
    }

    // Sửa theo cấu hình MySQL LOCAL của sinh viên

    // Đường dẫn kết nối đến cơ sở dữ liệu MySQL
    private static final String URL =
            "jdbc:mysql://localhost:3306/javaweb_ch1"
            + "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";

    // Tên tài khoản MySQL
    private static final String USER = "root";

    // Mật khẩu MySQL (thay bằng mật khẩu thực tế)
    private static final String PASSWORD = "";

    // Hàm mở kết nối đến cơ sở dữ liệu
    public static Connection open() throws SQLException {

        try {
            // Nạp MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("DA NAP MYSQL JDBC DRIVER!");

        } catch (ClassNotFoundException e) {

            System.out.println("KHONG TIM THAY MYSQL JDBC DRIVER!");

            throw new SQLException(
                    "MySQL JDBC Driver chua duoc nap", e);
        }

        // Thực hiện kết nối MySQL
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
        
     // Chạy riêng để kiểm tra kết nối MySQL
        public static void main(String[] args) {

            try (Connection conn = DbUtil.open()) {

                System.out.println("Ket noi MySQL thanh cong!");
                System.out.println("Database: " + conn.getCatalog());

            } catch (SQLException e) {

                System.out.println("Ket noi MySQL that bai!");
                e.printStackTrace();
            }
    }
}