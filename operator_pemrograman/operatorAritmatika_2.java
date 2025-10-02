package operator_pemrograman;
//Menyatakan bahwa file ini berada dalam package operator_pemrograman.
import java.io.*;
//Mengimpor semua class dari java.io, termasuk BufferedReader dan InputStreamReader untuk input.
public class operatorAritmatika_2 {
    public static void main(String[] args) throws IOException {
        //Mengimpor semua class dari java.io, termasuk BufferedReader dan InputStreamReader untuk input.
        //Mengimpor semua class dari java.io, termasuk BufferedReader dan InputStreamReader untuk input.
        //Mengimpor semua class dari java.io, termasuk BufferedReader dan InputStreamReader untuk input.
        
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //Membuat objek BufferedReader untuk membaca input dari pengguna melalui keyboard.
       
        System.out.print("Inputkan nilai a: ");
        int a = Integer.parseInt(input.readLine());
        //Menampilkan pesan untuk input a.
        //Membaca input dari user (tipe String) lalu mengubahnya ke int.
        
        System.out.print("Inputkan nilai b: ");
        int b = Integer.parseInt(input.readLine());    
       
        System.out.print("Inputkan nilai c: ");
        int c = Integer.parseInt(input.readLine());
        //Untuk input nilai b dan c.

        int hasil = a + b * c;
        //Melakukan operasi matematika.
        //Catatan: Operator * (perkalian) memiliki prioritas lebih tinggi daripada +, jadi perhitungan dilakukan seperti:
        System.out.println("\nMaka Hasil Perhitungan = " + hasil);
        //Menampilkan hasil akhir ke layar.
    }
        
    }
    

