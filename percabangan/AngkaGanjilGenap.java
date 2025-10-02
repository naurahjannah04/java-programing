package percabangan;
//Program ada di package percabangan.
import java.util.Scanner;
//Scanner digunakan untuk membaca input dari keyboard.
public class AngkaGanjilGenap {
    //Kelas utama bernama AngkaGanjilGenap.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Inputkan Angka Pertama: ");
        int angka1 = input.nextInt();
        System.out.print("Inputkan Angka Kedua: ");
        int angka2 = input.nextInt();
        //Program meminta user memasukkan dua angka.
        //Angka pertama disimpan ke variabel angka1.
        //Angka kedua disimpan ke variabel angka2.

        if (angka1 % 2 == 0) {
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
        } else {
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
        }
        //Operator modulus % digunakan untuk mencari sisa bagi.
        //Jika angka1 % 2 == 0 → berarti habis dibagi 2 → GENAP.
        //Jika tidak → GANJIL.
        if (angka2 % 2 == 0) {
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
        } else {
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
        }
        //Logika yang sama juga berlaku untuk angka kedua.
    }
}