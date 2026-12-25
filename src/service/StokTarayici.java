package service;

import model.Urunler;

import java.util.List;

//kritik stoktaki ürünleri arka planda tarayan thread
public class StokTarayici extends Thread {
    private final List<Urunler> urunler;
    private int bulunanSayisi = 0;
    private final RaporDefteri defter;
    //taranacak ürün listesi ve rapor defteri alınır
    public StokTarayici(List<Urunler> urunler, RaporDefteri defter) {
        super("StokTarayici");
        this.urunler = urunler;
        this.defter = defter;
    }
    //bulunan kritik ürün sayısını verir
    public int getBulunanSayisi() {
        return bulunanSayisi;
    }
    //ürünleri tek tek gezip kritik olanları deftere yazar
    @Override
    public void run() {
        System.out.println("Tarama yapılıyor.");
        for (Urunler urun : urunler) {
            try {
                Thread.sleep(300);
            }
            catch (InterruptedException e) {
                System.out.println("Tarama yarıda kesildi.");
                Thread.currentThread().interrupt();
                return;
                //tarama yapıldığı esnada threadi 300 ms boyunca bekletiyoruz
                //kesintiye uğrarsa hata mesajı yazdırıyoruz
            }
            if (urun.kritikMi()) {
                bulunanSayisi++;
                defter.satirEkle("Kritik stok: " + urun.getUrunKodu() + " - " + urun.getUrunAdi()
                        + " (kalan " + urun.getUrunStok() + ")");
            }
        }
        System.out.println("Tarama bitti. Kritik ürün sayısı: " + bulunanSayisi);
    }
}
