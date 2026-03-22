package Bai2;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PharmacyService {

    public void printMedicineList() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBContext.getConnection();
            stmt = conn.createStatement();

            String sql = "SELECT name, quantity FROM Medicine";
            rs = stmt.executeQuery(sql);

            System.out.println("=== DANH MỤC THUỐC ===");

            boolean isEmpty = true;

            while (rs.next()) {
                isEmpty = false;

                String name = rs.getString("name");
                int quantity = rs.getInt("quantity");

                System.out.println("Tên thuốc: " + name);
                System.out.println("Số lượng: " + quantity);
                System.out.println("----------------------");
            }

            if (isEmpty) {
                System.out.println("Kho thuốc hiện đang trống!");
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