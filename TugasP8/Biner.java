
package TugasP8;

public class Biner {
    String konversi(int n) {
        if (n == 0) return "0";
        String biner = "";
        while (n > 0) {
            biner = (n % 2) + biner;
            n /= 2;
        }
        return biner;
    }
}
