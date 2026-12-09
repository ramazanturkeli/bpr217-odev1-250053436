public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Ramazan Faruk Türkeli | 250053436");

        Oda oda1 = new Oda(101, "Tek", 1, 1000.0);
        Oda oda2 = new Oda(202, "Çift", 2, 2000.0);
        Oda oda3 = new Oda(303, "Aile", 4, 3000.0);

        oda1.bilgiYazdir();
        oda2.bilgiYazdir();
        oda3.bilgiYazdir();

        Misafir misafir1 = new Misafir("Ahmet", "Yilmaz", "05321112233");
        Misafir misafir2 = new Misafir("Ayse", "Demir", "5429998877");

        Rezervasyon rez1 = new Rezervasyon(misafir1, oda2, 2, 3);
        Rezervasyon rez2 = new Rezervasyon(misafir2, oda2, 2, 8);
        Rezervasyon rez3 = new Rezervasyon(misafir1, oda3, 4, 5);

        System.out.println("--- Fiyat Degismeden Once ---");
        rez1.ozetYazdir();
        rez2.ozetYazdir();
        rez3.ozetYazdir();

        oda2.fiyatGuncelle(10);

        System.out.println("--- Oda 202 Fiyatina %10 Zam Sonrasi ---");
        rez1.ozetYazdir();
        rez2.ozetYazdir();
        //Misafir hataliMisafir = new Misafir("Ali", "Kaya", "053211122334");
        //Rezervasyon hataliRez = new Rezervasyon(misafir1, oda1, 3, 2);
    }
}
