package util;

import model.Urunler;

import java.util.Comparator;

//ürün sıralama ölçütleri
public class SiralamaIslemleri {
    //fiyata göre sıralama (anonim sınıf)
    public static final Comparator<Urunler> FIYATA_GORE = new Comparator<Urunler>() {
        //güncel fiyatları karşılaştırır
        @Override
        public int compare(Urunler a, Urunler b) {
            return Double.compare(a.indirimliFiyat(), b.indirimliFiyat());
        }
    };
    //ada göre sıralama (iç sınıf)
    public static class AdaGore implements Comparator<Urunler> {
        //adları büyük-küçük harfe bakmadan karşılaştırır
        @Override
        public int compare(Urunler a, Urunler b) {
            return a.getUrunAdi().compareToIgnoreCase(b.getUrunAdi());
        }
    }
    //stoğa göre çoktan aza (lambda)
    public static final Comparator<Urunler> STOGA_GORE = (a, b) -> Integer.compare(b.getUrunStok(), a.getUrunStok());
    /*compare ile karşılaştırma işlemleri yapılır.
    a<b -> negatif sayı
    a=b -> sıfır
    a>b -> pozitif bir sayı döndürür.
    */
    //nesne oluşturulmasın diye private
    private SiralamaIslemleri() {
    }
    //menüdeki seçime göre comparator döndürür
    public static Comparator<Urunler> sec(int secim) {
        switch (secim) {
            case 2: return new AdaGore();
            case 3: return FIYATA_GORE;
            case 4: return STOGA_GORE;
            default: return null;
        }
    }
    //1. seçimin (koda göre sıralama) olmamasının sebebi sistemin, kodları önce alfabetik
    //sonrasında aynı harfle başlayan kodları sayı kısımlarına göre otomatik sıralamasıdır.
}
