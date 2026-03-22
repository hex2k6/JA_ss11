package Bai1;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PatientService {

    public void getAllPatients() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBContext.getConnection();
            stmt = conn.createStatement();

            String sql = "SELECT * FROM Patient";
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("-------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // QUAN TRỌNG: đóng kết nối
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}