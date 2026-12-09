package Prakk_09;

class Hewan {
    protected String jenis;
    protected String contoh;

    void tampil() {
        System.out.println(jenis);
        System.out.println("Contoh: " + contoh);
    }
}

class HewanBerkakiDua extends Hewan {
    HewanBerkakiDua() {
        jenis = "Hewan berkaki dua";
        contoh = "kangguru, ayam, bebek, dll";
    }
}

class HewanBerkakiEnam extends Hewan {
    HewanBerkakiEnam() {
        jenis = "Hewan berkaki enam";
        contoh = "capung, nyamuk, kupu-kupu, dll";
    }
}

class HewanBerkakiEmpat extends Hewan {
    HewanBerkakiEmpat() {
        jenis = "Hewan berkaki empat";
        contoh = "kucing, anjing, kuda, dll";
    }
}

class HewanBerkakiDelapan extends Hewan {
    HewanBerkakiDelapan() {
        jenis = "Hewan berkaki delapan";
        contoh = "kepiting, belalang, laba-laba, dll";
    }
}

public class HewanBerkaki {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");
        Hewan[] daftar = {
            new HewanBerkakiDua(), new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(), new HewanBerkakiDelapan()
        };
        for (Hewan h : daftar) System.out.println("- " + h.jenis.toLowerCase());

        System.out.println("\nContoh hewan:");
        for (Hewan h : daftar)
            System.out.println("- " + h.jenis.toLowerCase() + ": " + h.contoh);
    }
}

