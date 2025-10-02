package  Operator_ternary;
import java.util.Scanner;

public class KelolosanKerja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Jawablah pertanyaan berikut dengan 'ya' atau 'tidak':");

        System.out.print("1. Bersediakah Anda bekerja lembur? ");
        String jawaban1 = input.nextLine();

        System.out.print("2. Apakah Anda memiliki pengalaman di bidang ini? ");
        String jawaban2 = input.nextLine();

        System.out.print("3. Apakah Anda seorang pemain tim? ");
        String jawaban3 = input.nextLine();

        System.out.print("4. Apakah Anda bersedia mempelajari teknologi baru? ");
        String jawaban4 = input.nextLine();

        int jumlahYa = 0;
        jumlahYa += jawaban1.equalsIgnoreCase("ya") ? 1 : 0;
        jumlahYa += jawaban2.equalsIgnoreCase("ya") ? 1 : 0;
        jumlahYa += jawaban3.equalsIgnoreCase("ya") ? 1 : 0;
        jumlahYa += jawaban4.equalsIgnoreCase("ya") ? 1 : 0;

        String kelolosan = (jumlahYa >= 3) ? "Selamat Anda Lolos" : "Mohon Maaf Anda Tidak Lolos";

        System.out.println("Kelolosan Kerja: " + kelolosan);
    }
}