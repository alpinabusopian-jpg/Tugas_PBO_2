package Prakk_09;

class Hewan {
    protected String nama;   

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewan {
    Kucing(String nama) {
        this.nama = nama;
    }

    String display() {
        return nama;
    }
}

public class Main_04 {
    public static void main(String[] args) {
        Kucing k = new Kucing("Tom");
        System.out.println("Nama hewan: " + k.display());
        k.makan();
    }
}

