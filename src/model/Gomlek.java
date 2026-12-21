package model;

import exception.GecersizDegerException;

public class Gomlek extends UstGiyim {
    private String kumas;
    private String yakaTipi;
    public Gomlek(String urunKodu, String urunAdi, double urunFiyati, int urunStok,
                  String beden, String sezon, String kumas, String yakaTipi) {
        super(urunKodu, urunAdi, urunFiyati, urunStok, beden, sezon);
        setKumas(kumas);
        setYakaTipi(yakaTipi);
    }
    public String getKumas() {
        return kumas;
    }
    public void setKumas(String kumas) {
        if (kumas == null || kumas.trim().isEmpty()) {
            throw new GecersizDegerException("Kumaş boş olamaz.");
        }
        this.kumas = kumas.trim();
    }
    public String getYakaTipi() {
        return yakaTipi;
    }
    public void setYakaTipi(String yakaTipi) {
        if (yakaTipi == null || yakaTipi.trim().isEmpty()) {
            throw new GecersizDegerException("Yaka tipi boş olamaz.");
        }
        this.yakaTipi = yakaTipi.trim();
    }
    @Override
    public String kumasBilgisi() {
        return kumas;
    }
    @Override
    public String kesimBilgisi() {
        return yakaTipi + " yaka";
    }
    @Override
    public String yikamaTalimati() {
        return "40 derecede yıkayın, düşük ısıda ütüleyin.";
    }
    @Override
    public String dosyaSatiri() {
        return "GOMLEK," + ortakAlanlar() + "," + getBeden() + "," + getSezon() + "," + kumas + "," + yakaTipi;
    }
    @Override
    public String toString() {
        return super.toString() + " | Gömlek: " + kumas + ", " + yakaTipi + " yaka";
    }
}
