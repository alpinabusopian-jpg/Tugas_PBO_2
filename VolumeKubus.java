package Prakk_09;

class Kubus {
    private double sisi;                 

    public void setSisi(double sisi) {   
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class VolumeKubus {
    public static void main(String[] args) {
        Kubus k = new Kubus();
        k.setSisi(5);
        System.out.println("Sisi   = " + k.getSisi());
        System.out.println("Volume = " + k.hitungVolume());
    }
}

