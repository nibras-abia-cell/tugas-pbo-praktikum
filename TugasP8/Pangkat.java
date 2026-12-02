package TugasP8;

public class Pangkat {
    long hitung(int basis, int eksponen) {
        long hasil = 1;
        for (int i = 0; i < eksponen; i++) hasil *= basis;
        return hasil;
    }
}
