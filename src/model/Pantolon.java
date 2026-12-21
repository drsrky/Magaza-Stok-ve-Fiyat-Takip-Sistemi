package model;

public class Pantolon extends AltGiyim {
    public Pantolon(String kod, String ad, double fiyat, int stok, String beden, String kumas) {
        super(kod, ad, fiyat, stok, beden, kumas);
    }
    @Override
    public String kesimBilgisi() {
        return "Pantolon";
    }
    @Override
    public String yikamaTalimati() {
        return "Kumaş etiketindeki yıkama talimatına uyunuz.";
    }
    @Override
    public String dosyaSatiri() {
        return "PANTOLON," + ortakAlanlar() + "," + getBeden() + "," + getKumas();
    }
    @Override
    public String toString() {
        return super.toString() + " | Pantolon";
    }
}
