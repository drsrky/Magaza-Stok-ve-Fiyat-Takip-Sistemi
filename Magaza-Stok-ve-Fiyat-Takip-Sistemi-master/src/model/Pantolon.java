package model;

//pantolon ürünü
public class Pantolon extends AltGiyim {
    //gerekli bilgilerle nesne oluşturur
    public Pantolon(String kod, String ad, double fiyat, int stok, String beden, String kumas) {
        super(kod, ad, fiyat, stok, beden, kumas);
    }
    //kesim bilgisi
    @Override
    public String kesimBilgisi() {
        return "Pantolon";
    }
    //yıkama talimatı
    @Override
    public String yikamaTalimati() {
        return "Kumaş etiketindeki yıkama talimatına uyunuz.";
    }
    //Pantolon için ütü bilgisi
    @Override
    public String utuTalimati() {
        return "Ütü izine dikkat ederek tersten ütüleyin.";
    }
    //Pantolon için saklama önerisi
    @Override
    public String saklamaOnerisi() {
        return "Paçalarından askıya asarak saklayın.";
    }
    //dosyaya yazılacak satır
    @Override
    public String dosyaSatiri() {
        return "PANTOLON," + ortakAlanlar() + "," + getBeden() + "," + getKumas();
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return super.toString() + " | Pantolon";
    }
}
