package TugasP10;

public class Soal1 {
    public static void jalankan() {
        Bentuk[] daftar = {
            new PersegiPanjang(8, 5),
            new BujurSangkar(6),
            new Segitiga(10, 4),
            new Lingkaran(7)
        };

        for (Bentuk b : daftar) {
            System.out.println("Luas " + b.getClass().getSimpleName() + " = " + b.luas());
        }
    }
}

class Bentuk {
    double luas() { return 0; }
}

class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    double luas() { return panjang * lebar; }
}

class BujurSangkar extends Bentuk {
    double sisi;

    BujurSangkar(double sisi) { this.sisi = sisi; }

    @Override
    double luas() { return sisi * sisi; }
}

class Segitiga extends Bentuk {
    double alas, tinggi;

    Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    double luas() { return 0.5 * alas * tinggi; }
}

class Lingkaran extends Bentuk {
    double jariJari;

    Lingkaran(double jariJari) { this.jariJari = jariJari; }

    @Override
    double luas() { return Math.PI * jariJari * jariJari; }
}