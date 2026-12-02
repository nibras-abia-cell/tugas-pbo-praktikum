
package TugasP8;

public class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon; 
    private double total;

    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        hitungTotal();
    }

    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        hitungTotal();
    }

    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
        hitungTotal();
    }

    private void hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        total = subtotal - (subtotal * diskon / 100);
    }

    public void tampil() {
        System.out.println("Harga barang  : " + hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total harga   : " + total);
    }
}
