package TugasZoom;
import javax.swing.JOptionPane;
public class platkendaraan {
    public static void main(String[] args) {
        // Input kode plat dari pengguna
        String plat = JOptionPane.showInputDialog("Masukkan kode plat nomor:");

        String hasil;

        // Pencocokan dengan switch case
        switch (plat.toUpperCase()) {
            case "N":
                hasil = "Malang dan sekitarnya";
                break;
            case "L":
                hasil = "Surabaya";
                break;
            case "W":
                hasil = "Sidoarjo dan sekitarnya";
                break;
            case "P":
                hasil = "Jember, Banyuwangi dan sekitarnya";
                break;
            default:
                hasil = "Kode plat tidak dikenal";
        }

        // Tampilkan hasil
        System.out.println("Plat " + plat + " adalah: " + hasil);
    }
}


