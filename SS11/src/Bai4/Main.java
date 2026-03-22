package Bai4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientService service = new PatientService();

        System.out.print("Nhập tên bệnh nhân cần tìm: ");
        String name = sc.nextLine();

        service.searchPatient(name);
    }
}