package Prakk_07;

class SumpahPemuda {
    SumpahPemuda() {
        System.out.print("Kami putra dan putri Indonesia ");
    }

    void sumpah1() {
        System.out.println("mengaku bertumpah darah yang satu, tanah air Indonesia.");
    }

    void sumpah2() {
        System.out.println("Kami putra dan putri Indonesia mengaku berbangsa yang satu, bangsa Indonesia.");
    }

    void sumpah3() {
        System.out.println("Kami putra dan putri Indonesia menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class No4 {
    public static void main(String[] args) {
        SumpahPemuda s = new SumpahPemuda(); 
        s.sumpah1();
        s.sumpah2();
        s.sumpah3();
    }
}