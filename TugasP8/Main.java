
package TugasP8;

public class Main {
    public static void main(String[] args) {
        // no 1
        System.out.println("=======================================");
        System.out.println("5! = " + new Faktorial().hitung(5));
        System.out.println("=======================================");
        
        // no 2
        System.out.println("2^10 = " + new Pangkat().hitung(2, 10));
        System.out.println("=======================================");

        // no 3
        System.out.println("10 dalam biner = " + new Biner().konversi(10));
        System.out.println("=======================================");
        
        // no 4
        new Kasir(5000).tampil();
        new Kasir(5000, 3).tampil();
        new Kasir(5000, 3, 10).tampil();
        System.out.println("=======================================");
        
        // no 5
        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang putih = new PersegiPanjang(8, 4);
        System.out.println("Luas hitam = " + luar.luasHitam(putih));
        System.out.println("=======================================");
        
        // no 6
        Nilai n = new Nilai(80, 90, 70, 100);
        Rata r = n.hitungRata();
        System.out.println("Rata-rata = " + r.nilai);
        System.out.println("=======================================");
        
        // no 7
        int[] barisan = {6, 12, 24, 48, 96};
        new Barisan().tampil(barisan);
        System.out.println("=======================================");
        
    }
}