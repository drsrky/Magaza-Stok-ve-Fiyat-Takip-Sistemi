package service;

import model.Urunler;
import util.HesaplamaIslemleri;
import java.util.List;

//depo değerini ayrı bir thread içinde hesaplayan görev
public class StokRaporGorevi implements Runnable {
    private final List<Urunler> urunler;
    private double toplamDeger;
    private final RaporDefteri defter;
    //hesaplanacak ürün listesi ve rapor defteri alınır
    public StokRaporGorevi(List<Urunler> urunler, RaporDefteri defter) {
        this.urunler = urunler;
        this.defter = defter;
    }
    //thread çalışınca yapılacak işler
    @Override
    public void run() {
        //threadi başlatıyoruz
        for (Urunler urun : urunler)
            if (urun.kampanyadaMi()) defter.satirEkle("Kampanyalı ürün: " + urun.getUrunKodu() + " - " + urun.getUrunAdi());
        double toplam = HesaplamaIslemleri.toplamStokDegeri(urunler);
        synchronized (this) {
            toplamDeger = toplam;
        }
        //listedeki tüm ürünlerin toplam fiyatını hesaplıyor
    }
    //hesaplanan toplam değeri verir
    public synchronized double getToplamDeger() {
        return toplamDeger;
    }
}
