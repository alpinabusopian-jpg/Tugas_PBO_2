package Prakk_07;

import java.util.Scanner;

class Data {
    String nama;
    String npm;
    String kelas;

    void input(String nama, String npm, String kelas) {
        this.nama = nama;     
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampil() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class No7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Data d = new Data();

        System.out.print("Nama  : ");
        String nama = in.nextLine();
        System.out.print("NPM   : ");
        String npm = in.nextLine();
        System.out.print("Kelas : ");
        String kelas = in.nextLine();

        d.input(nama, npm, kelas);
        System.out.println("\n=== Data Anda ===");
        d.tampil();
    }
}