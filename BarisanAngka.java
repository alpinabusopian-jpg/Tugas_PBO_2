package Prakk_08;

class Barisan {
    int[] data;

    Barisan(int panjang) {
        data = new int[panjang];
    }
}
public class BarisanAngka {
    static void isiBarisan(Barisan b, int awal) {
        b.data[0] = awal;
        for (int i = 1; i < b.data.length; i++) {
            b.data[i] = b.data[i - 1] * 2;   
        }
    }
    static void tampilBarisan(Barisan b) {
        System.out.print("{");
        for (int i = 0; i < b.data.length; i++) {
            System.out.print(b.data[i]);
            if (i < b.data.length - 1) System.out.print(", ");
        }
        System.out.println("}");
    }
    public static void main(String[] args) {
        Barisan b = new Barisan(5);

        isiBarisan(b, 6);     
        tampilBarisan(b);      
    }
}
