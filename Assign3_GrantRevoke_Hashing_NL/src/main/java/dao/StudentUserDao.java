package dao;

import model.StudentUser;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentUserDao {
	
	static {
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	    } catch (ClassNotFoundException e) {
	        throw new RuntimeException("MySQL Driver not found. Put mysql-connector-j.jar in WEB-INF/lib", e);
	    }
	}


    private static final String URL =
        "jdbc:mysql://192.168.0.25:3306/comp3026_w2026_nl?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "comp3026_w2026_nl";
    private static final String PASS = "Nina@2026Class#1";

    private static final String INSERT_SQL =
        "INSERT INTO student_nl (username, password_hash, mobile, email) VALUES (?, ?, ?, ?)";

    private static final String SELECT_SQL =
        "SELECT id, username, password_hash, mobile, email FROM student_nl ORDER BY id DESC";

    // Method 1: Insert (PreparedStatement)
    public int insert(StudentUser u) throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPasswordHash());
            ps.setString(3, u.getMobile());
            ps.setString(4, u.getEmail());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    // Method 2: Select (PreparedStatement)
    public List<StudentUser> selectAll() throws SQLException {
        List<StudentUser> list = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(SELECT_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                StudentUser u = new StudentUser();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                list.add(u);
            }
        }
        return list;
    }
}
