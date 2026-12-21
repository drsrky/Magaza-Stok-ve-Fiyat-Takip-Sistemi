package model;

import exception.GecersizDegerException;

public abstract class AltGiyim extends Urunler {
    private String beden;
    private String kumas;
    public AltGiyim(String kod, String ad, double fiyat, int stok, String beden, String kumas) {
        super(kod, ad, fiyat, stok);
        setBeden(beden);
        setKumas(kumas);
    }
    public abstract String kesimBilgisi();
    public String getBeden(){
        return beden;
    }
    public void setBeden(String beden) {
        //Girilen değer karakterlerinin doğruluğuna veya değer girilip girilmediğne bakılır.
        if (beden == null || !beden.trim().toUpperCase().matches("XS|S|M|L|XL|XXL"))
            throw new GecersizDegerException("Beden XS, S, M, L, XL veya XXL olmalıdır.");
        this.beden = beden.trim().toUpperCase();
    }
    public String getKumas() {
        return kumas;
    }
    public void setKumas(String kumas) {
        if (kumas == null || kumas.trim().isEmpty()) throw new GecersizDegerException("Kumaş boş olamaz.");
       // kumaş değerinin boş olma kısmını kontrol ediyoru
        this.kumas = kumas.trim();
    }
    public String kumasBilgisi() {
        return kumas;
    }
    @Override
    public String kategori() {
        return "Alt Giyim";
    }
    @Override
    public String toString() {
        return super.toString() + " | Beden: " + beden + " | Kumaş: " + kumas;
    }
}
