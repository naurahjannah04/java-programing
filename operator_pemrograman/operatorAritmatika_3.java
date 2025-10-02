package operator_pemrograman;
//Menunjukkan bahwa file ini berada dalam package bernama operator_pemrograman.

public class operatorAritmatika_3 {
    //operatorAritmatika_3 adalah nama class utama.
    public static void main(String[] args) {
        //main() adalah method utama yang akan dieksekusi pertama kali saat program dijalankan.
        String nama1 = "Hummasoft";
        String nama2 = "Technology";
        //Mendefinisikan dua variabel bertipe String.
        //nama1 berisi "Hummasoft", dan nama2 berisi "Technology".

        String hasil = nama1 + nama2;
        //Menggabungkan dua string menggunakan operator +.
        //Hasilnya: "HummasoftTechnology" (tidak ada spasi karena tidak ditambahkan secara eksplisit).
        System.out.println(hasil);
        //Menampilkan hasil gabungan ke layar
    }
}
