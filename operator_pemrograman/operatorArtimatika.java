package operator_pemrograman;

public class operatorArtimatika {
    //Mendefinisikan package dan class Java bernama operatorAritmatika.
    public static void main(String[] args) {
        //Fungsi utama yang dijalankan pertama saat program dimulai.
        int angka1 = 10;
        int angka2 = 5;
        int hasil ;
        //angka1 dan angka2 adalah dua bilangan yang akan dihitung.
        //hasil digunakan untuk menyimpan hasil operasi yang akan ditampilkan.

        // Penjumlahan
        hasil = angka1 + angka2;
        System.out.println("Hasil penjumlahan = " + hasil);
        //Menjumlahkan 10 + 5 → hasil = 15.

        // Pengurangan
        hasil = angka1 - angka2;
        System.out.println("Hasil pengurangan = " + hasil);
        //Mengurangkan 10 - 5 → hasil = 5.

        // Perkalian
        hasil = angka1 * angka2;
        System.out.println("Hasil perkalian = " + hasil);
        //Mengalikan 10 * 5 → hasil = 50.

        // Pembagian 
        hasil = angka1 / angka2;
        System.out.println("Hasil pembagian = " + hasil);
        //Membagi 10 / 5 → hasil = 2 (karena menggunakan int, hasil pembagian dibulatkan ke bawah jika tidak genap).

        // Modulus
        hasil = angka1 % angka2;
        System.out.println("Hasil modulus = " + hasil);
        //Menghitung sisa bagi 10 % 5 → hasil = 0 (karena 10 habis dibagi 5).
        
    }
}
