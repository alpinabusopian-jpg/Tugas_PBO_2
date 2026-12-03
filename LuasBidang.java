package Prakk_08;

class Bidang {
    double panjang;
    double lebar;

    Bidang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double luas() {
        return panjang * lebar;
    }
}

public class LuasBidang {
    static double luasHitam(Bidang luar, Bidang dalam) {
        return luar.luas() - dalam.luas();
    }

    public static void main(String[] args) {
        Bidang luar = new Bidang(10, 5);   
        Bidang dalam = new Bidang(8, 4);   

        System.out.println("Luas bidang luar  : " + luar.luas());
        System.out.println("Luas bidang putih : " + dalam.luas());
        System.out.println("Luas bidang hitam : " + luasHitam(luar, dalam));
    }
}
