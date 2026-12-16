package TugasP10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("=== Latihan Praktikum Pewarisan Sifat Objek Lanjutan ===");
            System.out.println("1. Polimorfisme Bentuk");
            System.out.println("2. Interface Data Universitas");
            System.out.println("3. Override semua property");
            System.out.println("4. Property protected");
            System.out.println("5. Setter dan getter");
            System.out.println("6. Abstract class");
            System.out.println("7. Kendaraan");
            System.out.println("0. Keluar");
            System.out.print("Pilih soal: ");
            pilih = in.nextInt();
            System.out.println();

            switch (pilih) {
                case 1: Soal1.jalankan(); break;
                case 2: Soal2.jalankan(); break;
                case 3: Soal3.jalankan(); break;
                case 4: Soal4.jalankan(); break;
                case 5: Soal5.jalankan(); break;
                case 6: Soal6.jalankan(); break;
                case 7: Soal7.jalankan(); break;
                case 0: System.out.println("Selesai."); break;
                default: System.out.println("Pilihan tidak ada.");
            }
            System.out.println();
        } while (pilih != 0);
    }
}