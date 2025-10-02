package vscode;

public class biodatalengkap {
    public static void main(String[] args) {
        // Data biodata lengkap
        String namaLengkap = "Naurah jannah alice mufidah";
        String namaPanggilan = "Alice";
        String tempatLahir = "Sidoarjo";
        String tanggalLahir = "04 Desember 2009";
        char jenisKelamin = 'P';
        int umur = 15;
        String alamat = "Jl.HJ. Mukmin RT09/RW03";
        float tinggiBadan = 155; 
        double beratBadan = 53.5;   
        String makananKesukaan = "Gacoan";
        String minumanKesukaan = "Es Teh Manis";

        // Menampilkan biodata
        System.out.println("=== BIODATA LENGKAP ===");
        System.out.println("Nama Lengkap       : " + namaLengkap);
        System.out.println("Nama Panggilan     : " + namaPanggilan);
        System.out.println("Tempat, Tanggal Lahir : " + tempatLahir + ", " + tanggalLahir);
        System.out.println("Jenis Kelamin      : " + jenisKelamin);
        System.out.println("Umur               : " + umur + " tahun");
        System.out.println("Alamat             : " + alamat);
        System.out.println("Tinggi Badan       : " + tinggiBadan + " cm");
        System.out.println("Berat Badan        : " + beratBadan + " kg");
        System.out.println("Makanan Kesukaan   : " + makananKesukaan);
        System.out.println("Minuman Kesukaan   : " + minumanKesukaan);
    }
}
