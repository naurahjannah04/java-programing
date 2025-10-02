package operator_pemrograman;
//Menandakan bahwa file ini berada di dalam package bernama operator_pemrograman.

import java.util.Scanner;
//Mengimpor class Scanner dari Java untuk input data dari pengguna melalui keyboard.

public class operatorAritmatika_1 { 
        //Mendefinisikan class utama.
    public static void main(String[] args) 
        //Fungsi utama yang akan dijalankan saat program dijalankan.
        Scanner input = new Scanner (System.in);
        
        System.out.println("Inputkan alas: ");
        int alas = input.nextInt();

        System.out.println("Inputkan tinggi: ");
        int tinggi = input.nextInt();
        //Scanner input = new Scanner(System.in); → Membuat objek scanner untuk membaca input dari pengguna.
        //input.nextInt(); → Membaca input berupa bilangan bulat (integer).
        //Pengguna diminta untuk memasukkan alas dan tinggi dari segitiga.
    

        double luasSegitiga = 0.5 * (alas * tinggi);
        //Menghitung luas segitiga dengan rumus:
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
        //Menampilkan hasil perhitungan luas segitiga ke layar.
    }
    
}
