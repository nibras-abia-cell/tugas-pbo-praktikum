package TugasP10;

public class Soal6 {
    static abstract class Produk {
        protected String judul;
        protected String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public String getJudul() { return judul; }
        public void setJudul(String judul) { this.judul = judul; }

        public String getPenulis() { return penulis; }
        public void setPenulis(String penulis) { this.penulis = penulis; }

        abstract String getInfoProduk();
    }

    static class Komik extends Produk {
        private int jumlahHalaman;

        Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        String getInfoProduk() {
            return "Komik -> Judul: " + getJudul() + ", Penulis: " + getPenulis()
                    + ", Jumlah halaman: " + jumlahHalaman;
        }
    }

    static class Games extends Produk {
        private int waktuMain;

        Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        @Override
        String getInfoProduk() {
            return "Games -> Judul: " + getJudul() + ", Penulis: " + getPenulis()
                    + ", Waktu main: " + waktuMain + " jam";
        }
    }

    public static void jalankan() {
        // Produk p = new Produk(...);  // error: abstract class tidak bisa dibuat objeknya
        Produk komik = new Komik(120, "Naruto", "Masashi Kishimoto");
        Produk games = new Games(30, "Minecraft", "Mojang");
        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}