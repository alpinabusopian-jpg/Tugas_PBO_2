package Prakk_09;

class Produk {
    protected String judul;
    protected String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}

class Games extends Produk {
    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}

public class Main_05 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Mobile Legends", "Moonton");

        System.out.println("== Komik ==");
        komik.getInfoProduk();
        System.out.println("\n== Games ==");
        games.getInfoProduk();
    }
}