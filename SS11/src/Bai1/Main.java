package Bai1;

public class Main {
    public static void main(String[] args) {
        PatientService service = new PatientService();

        System.out.println("Danh sách bệnh nhân:");
        service.getAllPatients();
    }
}
