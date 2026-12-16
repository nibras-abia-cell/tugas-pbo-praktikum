package TugasP10;

public class Soal7 {
    static class Kendaraan {
        public String model;

        public Kendaraan(String model) { this.model = model; }

        public void informasi() {
            System.out.println("Model : " + model);
        }
    }

    static class Mobil extends Kendaraan {
        public String nama;
        public String jenis;

        public Mobil(String model, String nama, String jenis) {
            super(model);
            this.nama = nama;
            this.jenis = jenis;
        }

        @Override
        public void informasi() {
            System.out.println("== Mobil ==");
            super.informasi();
            System.out.println("Nama  : " + nama);
            System.out.println("Jenis : " + jenis);
        }
    }

    static class Pesawat extends Kendaraan {
        public String nama;
        public String jenis;

        public Pesawat(String model, String nama, String jenis) {
            super(model);
            this.nama = nama;
            this.jenis = jenis;
        }

        @Override
        public void informasi() {
            System.out.println("== Pesawat ==");
            super.informasi();
            System.out.println("Nama  : " + nama);
            System.out.println("Jenis : " + jenis);
        }
    }

    static class KapalLaut extends Kendaraan {
        public String nama;
        public String jenis;

        public KapalLaut(String model, String nama, String jenis) {
            super(model);
            this.nama = nama;
            this.jenis = jenis;
        }

        @Override
        public void informasi() {
            System.out.println("== Kapal Laut ==");
            super.informasi();
            System.out.println("Nama  : " + nama);
            System.out.println("Jenis : " + jenis);
        }
    }

    public static void jalankan() {
        Kendaraan[] daftar = {
            new Mobil("Sedan", "Toyota Camry", "Darat"),
            new Pesawat("Jet", "Boeing 737", "Udara"),
            new KapalLaut("Kargo", "KM Nusantara", "Laut")
        };

        for (Kendaraan k : daftar) {
            k.informasi();
            System.out.println();
        }
    }
}