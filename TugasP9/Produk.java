
package TugasP9;

class Produk {
    protected String judul;
    protected String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Komik");
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}

class Games extends Produk {
    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Games");
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}
