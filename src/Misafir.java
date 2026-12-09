public class Misafir {
    private String ad;
    private String soyad;
    private String telefon;

    public Misafir(String ad, String soyad, String telefon) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Ad bos olamaz");
        }
        if (soyad == null || soyad.isBlank()) {
            throw new IllegalArgumentException("Soyad bos olamaz");
        }
        if (telefon == null) {
            throw new IllegalArgumentException("Telefon null olamaz");
        }
        if (telefon.length() != 10 && telefon.length() != 11) {
            throw new IllegalArgumentException("Telefon 10 veya 11 haneli olmali");
        }
        for (int i = 0; i < telefon.length(); i++) {
            char karakter = telefon.charAt(i);
            if (karakter < '0' || karakter > '9') {
                throw new IllegalArgumentException("Telefon sadece rakamlardan olusmali");
            }
        }
        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
    }
    public String getAd() {
        return ad;
    }
    public String getSoyad() {
        return soyad;
    }
    public String getTelefon() {
        return telefon;
    }
    public void setTelefon(String telefon) {
        if (telefon == null) {
            throw new IllegalArgumentException("Telefon null olamaz");
        }
        if (telefon.length() != 10 && telefon.length() != 11) {
            throw new IllegalArgumentException("Telefon 10 veya 11 haneli olmali");
        }
        for (int i = 0; i < telefon.length(); i++) {
            char karakter = telefon.charAt(i);
            if (karakter < '0' || karakter > '9') {
                throw new IllegalArgumentException("Telefon sadece rakamlardan olusmali");
            }
        }
        this.telefon = telefon;
    }
    public String tamAd() {
        return ad + " " + soyad;
    }
}
