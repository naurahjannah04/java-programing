package LuasPanjang;

import javax.swing.JOptionPane;

public class LuasPersegiPanjang {
    public static void main(String[] args) {
        String inputPanjang = JOptionPane.showInputDialog("Masukkan panjang:");
        double panjang = Double.parseDouble(inputPanjang);

        String inputLebar = JOptionPane.showInputDialog("Masukkan lebar:");
        double lebar = Double.parseDouble(inputLebar);

        double luas = panjang * lebar;

        JOptionPane.showMessageDialog(null, 
            "Panjang = " + panjang + "\n" +
            "Lebar = " + lebar + "\n" +
            "Luas Persegi Panjang = " + luas);
    }
}