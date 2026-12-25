package model;

import exception.GecersizDegerException;

//gömlek ürünü
public class Gomlek extends UstGiyim {
    private String kumas;
    private String yakaTipi;
    //gerekli bilgilerle nesne oluşturur
    public Gomlek(String urunKodu, String urunAdi, double urunFiyati, int urunStok,
                  String beden, String sezon, String kumas, String yakaTipi) {
        super(urunKodu, urunAdi, urunFiyati, urunStok, beden, sezon);
        setKumas(kumas);
        setYakaTipi(yakaTipi);
    }
    //kumaş
    public String getKumas() {
        return kumas;
    }
    //kumaş boş olamaz
    public void setKumas(String kumas) {
        if (kumas == null || kumas.trim().isEmpty()) {
            throw new GecersizDegerException("Kumaş boş olamaz.");
        }
        this.kumas = kumas.replace(",", " ").trim();
    }
    //yaka tipi
    public String getYakaTipi() {
        return yakaTipi;
    }
    //yaka tipi boş olamaz
    public void setYakaTipi(String yakaTipi) {
        if (yakaTipi == null || yakaTipi.trim().isEmpty()) {
            throw new GecersizDegerException("Yaka tipi boş olamaz.");
        }
        this.yakaTipi = yakaTipi.replace(",", " ").trim();
    }
    //kumaş bilgisi
    @Override
    public String kumasBilgisi() {
        return kumas;
    }
    //kesim bilgisi
    @Override
    public String kesimBilgisi() {
        return yakaTipi + " yaka";
    }
    //yıkama talimatı
    @Override
    public String yikamaTalimati() {
        return "40 derecede yıkayın, düşük ısıda ütüleyin.";
    }
    //Gomlek için ütü bilgisi
    @Override
    public String utuTalimati() {
        return "Yaka ve manşetlerden başlayarak ütüleyin.";
    }
    //Gomlek için saklama önerisi
    @Override
    public String saklamaOnerisi() {
        return "Düğmeleri ilikli şekilde askıda saklayın.";
    }
    //dosyaya yazılacak satır
    @Override
    public String dosyaSatiri() {
        return "GOMLEK," + ortakAlanlar() + "," + getBeden() + "," + getSezon() + "," + kumas + "," + yakaTipi;
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return super.toString() + " | Gömlek: " + kumas + ", " + yakaTipi + " yaka";
    }
}
