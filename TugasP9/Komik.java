
package TugasP9;

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }


    void getInfoProduk() {
        System.out.println("Komik");
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah halaman : " + jumlahHalaman);
    }
}

class Games extends Produk {
    private int waktuMain = 0; 

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("Games");
        System.out.println("Judul      : " + judul);
        System.out.println("Penulis    : " + penulis);
        System.out.println("Waktu main : " + waktuMain + " jam");
    }
}
