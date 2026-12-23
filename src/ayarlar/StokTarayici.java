package service;

import model.Urunler;

import java.util.List;

public class StokTarayici extends Thread {
    private final List<Urunler> urunler;
    private int bulunanSayisi = 0;
    public StokTarayici(List<Urunler> urunler) {
        super("StokTarayici");
        this.urunler = urunler;
    }
    public int getBulunanSayisi() {
        return bulunanSayisi;
    }
    @Override
    public void run() {
        System.out.println("Tarama yapılıyor.");
        for (Urunler urun : urunler) {
            try {
                Thread.sleep(300);
            }
            // tarama yapıldığı esnada threadı 300 ms boyunca bekletiyoruz
            // kesintiye uğrarsa hata mesajı yazdırıyoruz
            catch (InterruptedException e) {
                System.out.println("Tarama yarıda kesildi.");
                Thread.currentThread().interrupt();
                return;
            }
            if (urun.kritikMi()) {
                bulunanSayisi++;
                System.out.println("Tarama kritik stok: " + urun.getUrunKodu() + " - " + urun.getUrunAdi()
                        + " (kalan " + urun.getUrunStok() + ")");
            }
        }
        System.out.println("Tarama bitti. Kritik ürün sayısı: " + bulunanSayisi);
    }
}
