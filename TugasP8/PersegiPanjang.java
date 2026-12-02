
package TugasP8;

public class PersegiPanjang {
    double panjang, lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double luas() {
        return panjang * lebar;
    }

    // objek sebagai parameter
    double luasHitam(PersegiPanjang putih) {
        return this.luas() - putih.luas();
    }
}
