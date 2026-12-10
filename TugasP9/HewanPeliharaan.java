
package TugasP9;

class HewanPeliharaan {
    protected String nama;

    HewanPeliharaan(String nama) { this.nama = nama; }

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends HewanPeliharaan {
    Kucing(String nama) { super(nama); }

    String display() {
        return nama;
    }
}
