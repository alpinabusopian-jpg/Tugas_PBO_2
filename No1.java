package Prakk_07;

class Mobil {
    String merk;
    int kecepatan;

    Mobil(String merk, int kecepatan) {   
        this.merk = merk;
        this.kecepatan = kecepatan;
    }

    void tampil() {
        System.out.println("Merk: " + merk + ", Kecepatan: " + kecepatan + " km/jam");
    }
}

public class No1 {
    public static void main(String[] args) {
        Mobil m1 = new Mobil("Toyota", 120);  
        Mobil m2 = new Mobil("Honda", 100);   
        m1.tampil();
        m2.tampil();
    }
}