package Prakk_08;

class HasilRata {
    int jumlahData;
    double total;
    double rataRata;

    HasilRata(int jumlahData, double total, double rataRata) {
        this.jumlahData = jumlahData;
        this.total = total;
        this.rataRata = rataRata;
    }
}

class DataNilai {
    private double[] nilai;
    DataNilai(double... nilai) {
        this.nilai = nilai;
    }
    HasilRata hitungRata() {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        double rata = (nilai.length == 0) ? 0 : total / nilai.length;
        return new HasilRata(nilai.length, total, rata);
    }
}

public class RataRata {
    public static void main(String[] args) {
        DataNilai data = new DataNilai(80, 75, 90, 85, 70);

        HasilRata hasil = data.hitungRata();

        System.out.println("Jumlah data : " + hasil.jumlahData);
        System.out.println("Total nilai : " + hasil.total);
        System.out.println("Rata-rata   : " + hasil.rataRata);
    }
}
