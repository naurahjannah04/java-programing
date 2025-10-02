package MateriKeTiga;

// Import library Scanner dari Java Utility, digunakan untuk input dari pengguna
import java.util.Scanner;

// Nama class utama, sesuai dengan nama file (tugas_1.java)
public class tugas_1 {

    // Fungsi utama dari program Java
    public static void main(String[] args) {

        // Membuat objek Scanner untuk mengambil input dari keyboard
        Scanner input = new Scanner(System.in);

        // Menampilkan instruksi kepada pengguna dan membaca input nama lengkap
        System.out.print("Inputkan Nama Lengkap: ");
        String nama = input.nextLine(); // Menggunakan nextLine() karena nama bisa mengandung spasi

        // Menampilkan instruksi dan membaca input usia (tipe data integer)
        System.out.print("Inputkan Usia: ");
        int usia = input.nextInt(); // nextInt() digunakan untuk membaca bilangan bulat

        // Membersihkan newline character dari buffer (karena setelah nextInt akan ada masalah dengan nextLine)
        input.nextLine(); // ini penting agar input berikutnya tidak langsung terbaca kosong

        // Menampilkan instruksi dan membaca input kota asal
        System.out.print("Inputkan kota: ");
        String kota = input.nextLine(); // Menggunakan nextLine() agar bisa menangkap nama kota yang memiliki spasi

        // Menampilkan instruksi dan membaca input tinggi badan (dalam bentuk desimal)
        System.out.print("Inputkan Tinggi (dalam cm): ");
        double tinggi = input.nextDouble(); // Menggunakan double karena tinggi bisa mengandung angka desimal

        // Menampilkan hasil yang telah dimasukkan pengguna
        System.out.println();
        System.out.println("========== OUTPUT ==========");
        System.out.println("Nama Lengkap : " + nama);
        System.out.println("Usia         : " + usia + " tahun");
        System.out.println("Kota         : " + kota);
        System.out.println("Tinggi Badan : " + tinggi + " cm");
        System.out.println("============================");

        // Menutup Scanner untuk menghindari memory leak
        input.close();
    }
}