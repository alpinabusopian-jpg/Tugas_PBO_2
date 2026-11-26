package Prakk_07;

class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampil() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
        System.out.println("Bagian dari civitas akademika Fakultas Teknik");
        System.out.println("-----------------------------------");
    }
}

class Dosen extends Civitas {
    Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends Civitas {
    Staff(String nama) {
        super(nama, "Staff");
    }
}

public class No6 {
    public static void main(String[] args) {
        Civitas d = new Dosen("Dr. Budi");
        Civitas m = new Mahasiswa("Alpin AS");
        Civitas s = new Staff("Siti");

        d.tampil();
        m.tampil();
        s.tampil();
    }
}