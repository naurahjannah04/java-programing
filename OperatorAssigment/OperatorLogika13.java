package OperatorAssigment;

import java.util.Scanner;

public class OperatorLogika13 {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Berikut ini manakah yang termasuk jenis operator di dalam pemrograman Java?");
        System.out.println("A. Operator Indosat");
        System.out.println("B. Operator Aritmatika");
        System.out.println("C. Operator Telkomsel");
        System.out.println("D. Operator Assignment");
        System.out.print("Jawaban Anda: ");

        char jawaban = input.next().charAt(0); // charAt(0) untuk mengkonversi dari string ke char

        boolean cekJawaban = (jawaban == 'B') || (jawaban == 'D');
        System.out.println("Hasil jawaban: " + cekJawaban);
    }
}

