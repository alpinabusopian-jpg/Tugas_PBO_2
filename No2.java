package Prakk_07;

import java.util.Scanner;

public class No2 {
    static int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Panjang: ");
        int p = in.nextInt();
        System.out.print("Lebar  : ");
        int l = in.nextInt();
        System.out.println("Keliling = " + hitungKeliling(p, l));
    }
}