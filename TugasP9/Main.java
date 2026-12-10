
package TugasP9;

public class Main {
    public static void main(String[] args) {

        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
        
        System.out.println("Contoh hewan:");
        new BerkakiDua().tampil();
        new BerkakiEnam().tampil();
        new BerkakiEmpat().tampil();
        new BerkakiDelapan().tampil();
        
     
        System.out.println("Luas segitiga = " + new Segitiga(10, 6).luas());

      
        Kubus k = new Kubus(4);
        System.out.println("Sisi   = " + k.getSisi());
        System.out.println("Volume = " + k.volume());

      
        Kucing kc = new Kucing("Tom");
        kc.makan();
        System.out.println("Nama hewan: " + kc.display());

        
        Komik komik = new Komik(120, "Naruto", "Masashi Kishimoto");
        Games games = new Games(30, "Minecraft", "Mojang");
        komik.getInfoProduk();
        games.getInfoProduk();
    }
    }
