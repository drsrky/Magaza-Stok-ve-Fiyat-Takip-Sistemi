package model;

//etek ürünü
public class Etek extends AltGiyim {
    //gerekli bilgilerle nesne oluşturur
    public Etek(String kod, String ad, double fiyat, int stok, String beden, String kumas) {
        super(kod, ad, fiyat, stok, beden, kumas);
    }
    //kesim bilgisi
    @Override
    public String kesimBilgisi() {
        return "Etek";
    }
    //yıkama talimatı
    @Override
    public String yikamaTalimati() {
        return "Kumaş etiketindeki yıkama talimatına uyunuz.";
    }
    //Etek için ütü bilgisi
    @Override
    public String utuTalimati() {
        return "Düşük ısıda tersten ütüleyin.";
    }
    //Etek için saklama önerisi
    @Override
    public String saklamaOnerisi() {
        return "Belinden klipsli askıya asın.";
    }
    //dosyaya yazılacak satır
    @Override
    public String dosyaSatiri() {
        return "ETEK," + ortakAlanlar() + "," + getBeden() + "," + getKumas();
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return super.toString() + " | Etek";
    }
}
