
package TugasP9;

class Bangun {
    protected double alas;
    protected double tinggi;

    Bangun(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class Segitiga extends Bangun {
    Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    double luas() {
        return 0.5 * alas * tinggi;
    }
}
