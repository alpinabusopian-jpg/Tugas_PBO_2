package Prakk_08;

import java.util.Scanner;

public class Berpangkat {
    private double basis;
    private int pangkat;

    public Berpangkat(double basis, int pangkat) {
        this.basis = basis;
        this.pangkat = pangkat;
    }

    public double hitung() {
        double hasil = 1;
        int p = Math.abs(pangkat);
        for (int i = 1; i <= p; i++) {
            hasil *= basis;
        }
        return (pangkat < 0) ? 1 / hasil : hasil;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan pokok : ");
        double basis = in.nextDouble();
        System.out.print("Masukkan pangkat        : ");
        int pangkat = in.nextInt();

        if (basis == 0 && pangkat < 0) {
            System.out.println("Hasil tidak terdefinisi (0 tidak boleh dipangkatkan negatif).");
        } else {
            Berpangkat b = new Berpangkat(basis, pangkat);
            System.out.println(basis + " ^ " + pangkat + " = " + b.hitung());
        }
    }
}
