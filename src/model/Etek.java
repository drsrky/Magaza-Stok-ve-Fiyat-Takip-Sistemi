package model;

public class Etek extends AltGiyim {
    public Etek(String kod, String ad, double fiyat, int stok, String beden, String kumas) {
        super(kod, ad, fiyat, stok, beden, kumas);
    }
    @Override
    public String kesimBilgisi() {
        return "Etek";
    }
    @Override
    public String yikamaTalimati() {
        return "Kumaş etiketindeki yıkama talimatına uyunuz.";
    }
    @Override
    public String dosyaSatiri() {
        return "ETEK," + ortakAlanlar() + "," + getBeden() + "," + getKumas();
    }
    @Override
    public String toString() {
        return super.toString() + " | Etek";
    }
}
