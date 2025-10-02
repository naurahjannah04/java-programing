package percabangan;
import java.io.*;
//Program ada di dalam package percabangan.
//Mengimpor seluruh library dari java.io.* karena kita menggunakan BufferedReader untuk membaca input dari user.
public class penentuanhargacelana {
    public static void main(String[] args) throws IOException {
        //Kelas utama bernama penentuanhargacelana.
        //main adalah titik awal program.
        //Ditambahkan throws IOException karena BufferedReader bisa menghasilkan error saat membaca input.
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //Membuat objek input dari BufferedReader untuk membaca string dari keyboard.
        System.out.print("Merknya apa: ");
        String merk = input.readLine();
        //Program menanyakan "Merknya apa:" lalu user mengetik merk celana.
        //Input user disimpan dalam variabel merk.
        int ukuran = 0;
        int harga = 0;
        //Menyediakan variabel ukuran untuk menyimpan ukuran celana, dan harga untuk menyimpan harga sesuai merk dan ukuran.
        if (merk.equals("ABC")) {
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 160000;
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 180000;
            }
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);
            //User memasukkan ukuran celana.
            //Jika ukuran 26–30 → harga Rp. 160.000
            //Jika ukuran 31–34 → harga Rp. 180.000
            //Program menampilkan merk, ukuran, dan harga.
        } else if (merk.equals("DEF")) {
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());
            //Jika "DEF" → masuk blok kedua.
            //Jika merk lain → program tidak menampilkan harga (karena tidak ada else tambahan).
            //Mengecek merk yang diinput user:
            //Jika "ABC" → masuk blok pertama.
            //Jika merk lain → program tidak menampilkan harga (karena tidak ada else tambahan).
            System.out.println("Merk: " + merk);
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 210000;
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 220000;
            }
            System.out.println("Merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);
            //Sama seperti merk "ABC", tapi harganya berbeda:
            //Ukuran 26–30 → Rp. 210.000
            //Ukuran 31–34 → Rp. 220.000
        }
    }
}