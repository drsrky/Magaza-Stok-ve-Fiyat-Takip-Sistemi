package model;

import exception.GecersizDegerException;

//pantolon ve etek için ortak üst sınıf
public abstract class AltGiyim extends Urunler implements BakimYapilabilir {
    private String beden;
    private String kumas;
    //gerekli bilgilerle nesne oluşturur
    public AltGiyim(String kod, String ad, double fiyat, int stok, String beden, String kumas) {
        super(kod, ad, fiyat, stok);
        setBeden(beden);
        setKumas(kumas);
    }
    //kesim bilgisi
    public abstract String kesimBilgisi();
    //her alt giyim türünün saklanma şekli farklı olduğu için abstract yaptık
    @Override
    public abstract String saklamaOnerisi();
    //beden
    public String getBeden() {
        return beden;
    }
    //beden listede var mı kontrol edilir
    public void setBeden(String beden) {
        if (beden == null || !beden.trim().toUpperCase().matches("XS|S|M|L|XL|XXL"))
            //Girilen beden karakterlerinin doğruluğuna veya değer girilip girilmediğine bakılır.
            throw new GecersizDegerException("Beden XS, S, M, L, XL veya XXL olmalıdır.");
        this.beden = beden.trim().toUpperCase();
    }
    //kumaş
    public String getKumas() {
        return kumas;
    }
    //kumaş boş olamaz
    public void setKumas(String kumas) {
        if (kumas == null || kumas.trim().isEmpty()) throw new GecersizDegerException("Kumaş boş olamaz.");
        //Kumaş değerinin boş olması durumunu kontrol ediyoruz.
        this.kumas = kumas.replace(",", " ").trim();
    }
    //kumaş bilgisi
    public String kumasBilgisi() {
        return kumas;
    }
    //kategori adı
    @Override
    public String kategori() {
        return "Alt Giyim";
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return super.toString() + " | Beden: " + beden + " | Kumaş: " + kumas;
    }
}
