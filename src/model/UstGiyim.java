package model;

import exception.GecersizDegerException;

public abstract class UstGiyim extends Urunler {
    private static final String[] GECERLI_BEDENLER;
    static {
        GECERLI_BEDENLER = new String[]{"XS", "S", "M", "L", "XL", "XXL"};
    }
    private String beden;
    private String sezon;
    public UstGiyim(String urunKodu, String urunAdi, double urunFiyati, int urunStok,
                    String beden, String sezon) {
        super(urunKodu, urunAdi, urunFiyati, urunStok);
        setBeden(beden);
        setSezon(sezon);
    }
    public abstract String kumasBilgisi();
    public abstract String kesimBilgisi();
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
    public String getBeden() {
        return beden;
    }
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
    public String getSezon() {
        return sezon;
    }
    public void setSezon(String sezon) {
        if (sezon == null || sezon.trim().isEmpty()) {
            throw new GecersizDegerException("Sezon boş olamaz.");
        }
        this.sezon = sezon.trim();
    }
    @Override
    public String kategori() {
        return "Üst Giyim";
    }
    @Override
    public String toString() {
        return super.toString() + " | " + beden + ", " + sezon;
    }
}
