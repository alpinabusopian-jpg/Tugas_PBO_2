package Prakk_09;

class Bangun {
    protected double alas;
    protected double tinggi;
}

class Segitiga extends Bangun {
    Segitiga(double alas, double tinggi) {
        this.alas = alas;      
        this.tinggi = tinggi;
    }

    double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class LuasSegitiga {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Luas segitiga = " + s.hitungLuas());
    }
}