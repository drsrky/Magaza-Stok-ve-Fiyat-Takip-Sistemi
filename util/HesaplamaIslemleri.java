package util;

import model.Urunler;

import java.util.List;

//hesaplama işlemlerinin yapıldığı yardımcı sınıf
public class HesaplamaIslemleri {
    public static final int KOLI_ADEDI = 12;
    //nesne oluşturulmasın diye private
    private HesaplamaIslemleri() {
    }
    //sayıyı iki basamağa yuvarlar
    public static double yuvarla(double deger) {
        return yuvarla(deger, 2);
        //sayıyı virgülden sonraki iki basamağa yuvarlamak için diğer metoda yönlendiriyoruz
    }
    //sayıyı istenen basamağa yuvarlar
    public static double yuvarla(double deger, int basamak) {
        double carpan = Math.pow(10, basamak);
        //pow ile üs alma işlemi yapılır
        return Math.round(deger * carpan) / carpan;
        //round ile tamsayıya yuvarlama yapıyoruz
    }
    //kaç tam koli olduğunu bulur
    public static int koliSayisi(int stok) {
        return stok / KOLI_ADEDI;
    }
    //koliye girmeyen adet
    public static int kalanAdet(int stok) {
        return stok % KOLI_ADEDI;
    }
    //stoktaki ürünlerin toplam değeri
    public static double toplamStokDegeri(List<? extends Urunler> urunler) {
        double toplam = 0;
        for (Urunler urun : urunler) {
            toplam += urun.getUrunStok() * urun.getUrunFiyati();
        }
        return yuvarla(toplam);
    }
    //ürünlerin ortalama fiyatı
    public static double ortalamaFiyat(List<? extends Urunler> urunler) {
        if (urunler.isEmpty()) return 0;
        double toplam = 0;
        for (Urunler urun : urunler) {
            toplam += urun.getUrunFiyati();
        }
        return toplam / urunler.size();
    }
    //IndırımTablosu'na göre uygun indirim bulunur
    public static int onerilenIndirim(double fiyat) {
        return IndirimTablosu.oranBul(fiyat);
    }
    //listedeki en küçük elemanı bulan generic metot
    public static <E extends Comparable<E>> E enKucuk(List<E> liste) {
        E enKucuk = liste.get(0);
        for (E oge : liste) {
            if (oge.compareTo(enKucuk) < 0) {
                enKucuk = oge;
            }
        }
        return enKucuk;
    }
    //indirim tablosunu metin olarak verir
    public static String indirimTablosuMetni() {
        return IndirimTablosu.tabloMetni();
    }
    //tutarın tam lira kısmı
    public static int liraKismi(double tutar) {
        return (int) tutar;
    }
}
