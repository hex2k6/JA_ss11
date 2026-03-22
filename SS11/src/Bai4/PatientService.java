package Bai4;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PatientService {

    // Hàm lọc input nguy hiểm
    private String sanitizeInput(String input) {
        if (input == null) return "";

        // loại bỏ ký tự nguy hiểm
        input = input.replace("'", "");
        input = input.replace("--", "");
        input = input.replace(";", "");

        return input;
    }

    public void searchPatient(String nameInput) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBContext.getConnection();
            stmt = conn.createStatement();

            String safeInput = sanitizeInput(nameInput);

            String sql = "SELECT * FROM Patient WHERE name = '" + safeInput + "'";
            rs = stmt.executeQuery(sql);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("-------------------");
            }

            if (!found) {
                System.out.println("Không tìm thấy bệnh nhân!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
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