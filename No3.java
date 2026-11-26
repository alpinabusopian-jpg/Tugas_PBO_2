package Prakk_07;

import java.util.Scanner;

public class No3 {
    static int tebak(int bulan, int tanggal) {
        int hasil = bulan * 5;
        hasil = hasil + 6;
        hasil = hasil * 4;
        hasil = hasil + 9;
        hasil = hasil * 5;
        hasil = hasil + tanggal;
        hasil = hasil - 165;
        return hasil;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Bulan lahir (1-12): ");
        int b = in.nextInt();
        System.out.print("Tanggal lahir     : ");
        int t = in.nextInt();
        System.out.println("Hasil akhir = " + tebak(b, t));
    }
}