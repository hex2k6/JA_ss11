package Bai3;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BedService {

    public void updateBedStatus(String bedId) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBContext.getConnection();

            String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";
            ps = conn.prepareStatement(sql);

            ps.setString(1, "Occupied");
            ps.setString(2, bedId);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                System.out.println(" Mã giường không tồn tại!");
            } else {
                System.out.println("Cập nhật trạng thái giường thành công!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}