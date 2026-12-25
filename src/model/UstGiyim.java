package model;

import exception.GecersizDegerException;

//tişört ve gömlek için ortak üst sınıf
public abstract class UstGiyim extends Urunler implements BakimYapilabilir {
    private static final String[] GECERLI_BEDENLER;
    static {
        GECERLI_BEDENLER = new String[]{"XS", "S", "M", "L", "XL", "XXL"};
    }
    private String beden;
    private String sezon;
    //gerekli bilgilerle nesne oluşturur
    public UstGiyim(String urunKodu, String urunAdi, double urunFiyati, int urunStok,
                    String beden, String sezon) {
        super(urunKodu, urunAdi, urunFiyati, urunStok);
        setBeden(beden);
        setSezon(sezon);
    }
    //kumaş bilgisi
    public abstract String kumasBilgisi();
    //kesim bilgisi
    public abstract String kesimBilgisi();
    //geçerli bedenleri virgülle birleştirir
    public static String bedenListesi() {
        String sonuc = "";
        for (int i = 0; i < GECERLI_BEDENLER.length; i++) {
            sonuc += GECERLI_BEDENLER[i];
            if (i < GECERLI_BEDENLER.length - 1) {
                sonuc += ", ";
            }
        }
        return sonuc;
    }
    //beden
    public String getBeden() {
        return beden;
    }
    //beden listede var mı kontrol edilir
    public void setBeden(String beden) {
        if (beden == null) {
            throw new GecersizDegerException("Beden boş olamaz.");
        }
        boolean gecerli = false;
        for (String b : GECERLI_BEDENLER) {
            if (b.equalsIgnoreCase(beden.trim())) {
                gecerli = true;
                break;
            }
        }
        if (!gecerli) {
            throw new GecersizDegerException("Geçersiz beden. Seçenekler: " + bedenListesi());
        }
        this.beden = beden.trim().toUpperCase();
    }
    //sezon
    public String getSezon() {
        return sezon;
    }
    //sezon boş olamaz
    public void setSezon(String sezon) {
        if (sezon == null || sezon.trim().isEmpty()) {
            throw new GecersizDegerException("Sezon boş olamaz.");
        }
        this.sezon = sezon.replace(",", " ").trim();
    }
    //kategori adı
    @Override
    public String kategori() {
        return "Üst Giyim";
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return super.toString() + " | " + beden + ", " + sezon;
    }
}
