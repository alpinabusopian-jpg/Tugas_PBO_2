package Prakk_09;

class Komik extends Produk {
    private final int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProduk() {
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah halaman : " + jumlahHalaman);
    }
}

class Games extends Produk {
    private final int waktuMain; 

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("Judul      : " + judul);
        System.out.println("Penulis    : " + penulis);
        System.out.println("Waktu main : " + waktuMain + " jam");
    }
}

public class Main_06 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(3, "Mobile Legends", "Moonton");

        komik.getInfoProduk();
        System.out.println();
        games.getInfoProduk();
    }
}