
package TugasP9;


public class Hewan {
    protected String jenisKaki;   
    protected String contoh;      

    Hewan(String jenisKaki, String contoh) {
        this.jenisKaki = jenisKaki;
        this.contoh = contoh;
    }

    void tampil() {
        System.out.println("- hewan berkaki " + jenisKaki + ": " + contoh);
    }
    
}

class BerkakiDua extends Hewan {
    BerkakiDua() { super("dua", "kangguru, ayam, bebek, dll"); }
}

class BerkakiEnam extends Hewan {
    BerkakiEnam() { super("enam", "capung, nyamuk, kupu-kupu, dll"); }
}

class BerkakiEmpat extends Hewan {
    BerkakiEmpat() { super("empat", "kucing, anjing, kuda, dll"); }
}

class BerkakiDelapan extends Hewan {
    BerkakiDelapan() { super("delapan", "kepiting, belalang, laba-laba, dll"); }
}
   
