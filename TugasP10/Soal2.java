package TugasP10;

public class Soal2 {
    interface DataUniversitas {
        void tampilData();
    }

    static class UniversitasCianjur implements DataUniversitas {
        private String nama = "Universitas Suryakancana";
        private String alamat = "Pasir Gede";
        private String telepon = "08123-3210-3123";
        private String provinsi = "Jawa Barat";
        private String negara = "Indonesia";

        @Override
        public void tampilData() {
            System.out.println("Data Universitas Cianjur");
            System.out.println("Nama Universitas : " + nama);
            System.out.println("Alamat           : " + alamat);
            System.out.println("Telepon          : " + telepon);
            System.out.println("Provinsi         : " + provinsi);
            System.out.println("Negara           : " + negara);
        }
    }

    public static void jalankan() {
        DataUniversitas u = new UniversitasCianjur();
        u.tampilData();
    }
}