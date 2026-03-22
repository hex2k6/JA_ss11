package Bai5;

import java.util.List;

public class DoctorService {
    private DoctorDAO dao = new DoctorDAO();

    public List<Doctor> getAllDoctors() {
        return dao.getAllDoctors();
    }

    public boolean addDoctor(Doctor d) {
        if (d.getId().isEmpty() || d.getName().isEmpty()) {
            System.out.println("Không được để trống!");
            return false;
        }
        return dao.addDoctor(d);
    }

    public void statistic() {
        dao.countBySpecialty();
    }
}