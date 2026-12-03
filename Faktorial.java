package Prakk_08;

import java.util.Scanner;

public class Faktorial {
    private int n;

    public Faktorial(int n) {
        this.n = n;
    }

    public long hitung() {
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public String uraian() {
        if (n <= 1) return n + "! = 1";
        StringBuilder sb = new StringBuilder(n + "! = ");
        for (int i = n; i >= 1; i--) {
            sb.append(i);
            if (i > 1) sb.append(" x ");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int n = in.nextInt();

        if (n < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else if (n > 20) {
            System.out.println("Bilangan terlalu besar.");
        } else {
            Faktorial f = new Faktorial(n);
            System.out.println(f.uraian() + " = " + f.hitung());
        }
    }
}
