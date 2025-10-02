package MateriKeEmpat;

import java.util.Scanner;

public class tugas_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inputkan Nama Lengkap: ");
        String nama = input.nextLine();

        System.out.print("Inputkan Usia: ");
        int usia = input.nextInt();

        System.out.print("Inputkan kota: ");
        String kota = input.next();

        System.out.print("Inputkan Tinggi: ");
        Double tinggi = input.nextDouble();

        System.out.println("================OUTPUT================");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("Usia: " + usia);
        System.out.println("Kota: " + kota);
        System.out.println("Tinggi: " + tinggi);
    }
}

