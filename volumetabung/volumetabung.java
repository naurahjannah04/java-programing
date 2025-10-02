package volumetabung;

import java.util.Scanner;

public class volumetabung {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Inputkan Jarijari: ");
        Double Jarijari = input.nextDouble();

        System.out.print("Inputkan tinggi tabung: ");
        Double tinggi = input.nextDouble();

        Double volumeTabung = 2 * 3.14 *  Jarijari * Jarijari * tinggi;
        System.out.println("\nMaka volume tabung= " + volumeTabung);
    }
}