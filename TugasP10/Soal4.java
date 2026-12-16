package TugasP10;

public class Soal4 {
    static class Produk {
        protected String judul;
        protected String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        String getInfoProduk() {
            return "Judul: " + judul + ", Penulis: " + penulis;
        }
    }

    static class Komik extends Produk {
        private int jumlahHalaman;

        Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        String getInfoProduk() {
            return "Komik -> Judul: " + judul + ", Penulis: " + penulis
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
            return "Games -> Judul: " + judul + ", Penulis: " + penulis
                    + ", Waktu main: " + waktuMain + " jam";
        }
    }

    public static void jalankan() {
        Produk komik = new Komik(120, "Naruto", "Masashi Kishimoto");
        Produk games = new Games(30, "Minecraft", "Mojang");
        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}