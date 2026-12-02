
package TugasP8;

public class Nilai {
    private int[] data;

    // constructor menerima sejumlah nilai
    public Nilai(int... data) {
        this.data = data;
    }

    // mengembalikan objek Rata
    public Rata hitungRata() {
        int jumlah = 0;
        for (int d : data) jumlah += d;
        return new Rata((double) jumlah / data.length);
    }
}

class Rata {
    double nilai;
    Rata(double nilai) { this.nilai = nilai; }
}
