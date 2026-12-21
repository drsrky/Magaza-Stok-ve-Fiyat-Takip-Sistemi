package model;

import exception.GecersizDegerException;

public class Tisort extends UstGiyim {
    private String kumas;
    private String kolTipi;
    public Tisort(String urunKodu, String urunAdi, double urunFiyati, int urunStok,
                  String beden, String sezon, String kumas, String kolTipi) {
        super(urunKodu, urunAdi, urunFiyati, urunStok, beden, sezon);
        setKumas(kumas);
        setKolTipi(kolTipi);
    }
    public Tisort(String urunKodu, String urunAdi, double urunFiyati, String beden) {
        this(urunKodu, urunAdi, urunFiyati, 0, beden, "Yaz", "Pamuk", "Kısa");
    }
    public String getKumas() {
        return kumas;
    }
    public void setKumas(String kumas) {
        if (kumas == null || kumas.trim().isEmpty()) throw new GecersizDegerException("Kumaş boş olamaz.");
        this.kumas = kumas.trim();
    }
    public String getKolTipi() {
        return kolTipi;
    }
    public void setKolTipi(String kolTipi) {
        if (kolTipi == null || kolTipi.trim().isEmpty()) throw new GecersizDegerException("Kol tipi boş olamaz.");
        this.kolTipi = kolTipi.trim();
    }
    @Override
    public String kumasBilgisi() {
        return kumas;
    }
    @Override
    public String kesimBilgisi() {
        return kolTipi + " kol";
    }
    @Override
    public String yikamaTalimati() {
        return "30 derecede, ters çevirerek yıkayın.";
    }
    @Override
    public String dosyaSatiri() {
        return "TISORT," + ortakAlanlar() + "," + getBeden() + "," + getSezon() + "," + kumas + "," + kolTipi;
    }
    @Override
    public String toString() {
        return super.toString() + " | Tişört: " + kumas + ", " + kolTipi + " kol";
    }
}
