
package TugasP8;

public class Barisan {
    // array adalah objek, sehingga dikirim sebagai referensi
    void tampil(int[] angka) {
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i] + (i < angka.length - 1 ? ", " : "\n"));
        }
    }
}
