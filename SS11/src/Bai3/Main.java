package Bai3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BedService service = new BedService();

        System.out.print("Nhập mã giường: ");
        String bedId = sc.nextLine();

        service.updateBedStatus(bedId);
    }
}
