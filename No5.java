package Prakk_07;

import java.util.Scanner;

public class No5 {
    static int faktorial(int n) {
        if (n <= 1) {
            return 1;                   
        }
        return n * faktorial(n - 1);     
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int n = in.nextInt();
        System.out.println(n + "! = " + faktorial(n));
    }
}