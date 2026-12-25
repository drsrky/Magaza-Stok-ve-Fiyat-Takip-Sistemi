package model;

import exception.GecersizDegerException;

//tişört ürünü
public class Tisort extends UstGiyim {
    private String kumas;
    private String kolTipi;
    //gerekli bilgilerle nesne oluşturur
    public Tisort(String urunKodu, String urunAdi, double urunFiyati, int urunStok,
                  String beden, String sezon, String kumas, String kolTipi) {
        super(urunKodu, urunAdi, urunFiyati, urunStok, beden, sezon);
        setKumas(kumas);
        setKolTipi(kolTipi);
    }
    //sadece temel bilgiler verilirse diğerleri varsayılan atanır
    public Tisort(String urunKodu, String urunAdi, double urunFiyati, String beden) {
        this(urunKodu, urunAdi, urunFiyati, 0, beden, "Yaz", "Pamuk", "Kısa");
    }
    //kumaş
    public String getKumas() {
        return kumas;
    }
    //kumaş boş olamaz
    public void setKumas(String kumas) {
        if (kumas == null || kumas.trim().isEmpty()) throw new GecersizDegerException("Kumaş boş olamaz.");
        this.kumas = kumas.replace(",", " ").trim();
    }
    //kol tipi
    public String getKolTipi() {
        return kolTipi;
    }
    //kol tipi boş olamaz
    public void setKolTipi(String kolTipi) {
        if (kolTipi == null || kolTipi.trim().isEmpty()) throw new GecersizDegerException("Kol tipi boş olamaz.");
        this.kolTipi = kolTipi.replace(",", " ").trim();
    }
    //kumaş bilgisi
    @Override
    public String kumasBilgisi() {
        return kumas;
    }
    //kesim bilgisi
    @Override
    public String kesimBilgisi() {
        return kolTipi + " kol";
    }
    //yıkama talimatı
    @Override
    public String yikamaTalimati() {
        return "30 derecede, ters çevirerek yıkayın.";
    }
    //Tisort için ütü bilgisi
    @Override
    public String utuTalimati() {
        return "Baskılı kısma ütü değdirmeyin.";
    }
    //Tisort için saklama önerisi
    @Override
    public String saklamaOnerisi() {
        return "Katlayarak rafta saklayın.";
    }
    //dosyaya yazılacak satır
    @Override
    public String dosyaSatiri() {
        return "TISORT," + ortakAlanlar() + "," + getBeden() + "," + getSezon() + "," + kumas + "," + kolTipi;
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return super.toString() + " | Tişört: " + kumas + ", " + kolTipi + " kol";
    }
}
