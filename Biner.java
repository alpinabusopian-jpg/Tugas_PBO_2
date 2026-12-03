package Prakk_08;

import java.util.Scanner;

public class Biner {
    public static String keBiner(int desimal) {
        if (desimal == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (desimal > 0) {
            sb.insert(0, desimal % 2);   
            desimal /= 2;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat : ");
        int angka = in.nextInt();

        if (angka < 0) {
            System.out.println("Masukkan bilangan bulat tidak negatif.");
        } else {
            System.out.println("Bilangan biner dari " + angka + " adalah " + keBiner(angka));
        }
    }
}

