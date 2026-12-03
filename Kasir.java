package Prakk_08;

import java.util.Scanner;

public class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;   

    // Constructor 1
    public Kasir(double hargaBarang) {
        this(hargaBarang, 1, 0);
    }

    // Constructor 2
    public Kasir(double hargaBarang, int jumlahBarang) {
        this(hargaBarang, jumlahBarang, 0);
    }

    // Constructor 3
    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * diskon / 100;
        return subtotal - potongan;
    }

    public void cetak() {
        System.out.println("\n===== STRUK KASIR =====");
        System.out.printf("Harga barang  : %.2f%n", hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + " %");
        System.out.printf("Total bayar   : %.2f%n", hitungTotal());
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Data yang diketahui:");
        System.out.println("1. Harga barang saja");
        System.out.println("2. Harga barang dan jumlah barang");
        System.out.println("3. Harga barang, jumlah barang, dan diskon");
        System.out.print("Pilih (1/2/3): ");
        int pilih = in.nextInt();

        System.out.print("Harga barang  : ");
        double harga = in.nextDouble();

        Kasir k;
        if (pilih == 1) {
            k = new Kasir(harga);
        } else if (pilih == 2) {
            System.out.print("Jumlah barang : ");
            int jumlah = in.nextInt();
            k = new Kasir(harga, jumlah);
        } else if (pilih == 3) {
            System.out.print("Jumlah barang : ");
            int jumlah = in.nextInt();
            System.out.print("Diskon (%)    : ");
            double diskon = in.nextDouble();
            k = new Kasir(harga, jumlah, diskon);
        } else {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        k.cetak();
    }
}
