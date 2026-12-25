package model;

import exception.GecersizDegerException;
import exception.StokYetersizException;
import util.HesaplamaIslemleri;

import java.time.LocalDate;

//bütün ürünlerin ortak üst sınıfı
public abstract class Urunler implements FiyatHesaplanabilir, StokTakipEdilebilir, Comparable<Urunler> {
    public static final int MAKS_STOK = 1000;
    public static final int KRITIK_STOK = 5;
    private static int urunSayaci = 0;
    private final String urunKodu;
    private String urunAdi;
    private double urunFiyati;
    private int urunStok;
    private byte indirimOrani;
    private LocalDate kampanyaBaslangic;
    private LocalDate kampanyaBitis;

    //ortak alanlar kontrol edilerek atanır
    public Urunler(String urunKodu, String urunAdi, double urunFiyati, int urunStok) {
        if (urunKodu == null || urunKodu.trim().isEmpty()) throw new GecersizDegerException("Ürün kodu boş olamaz.");
        this.urunKodu = urunKodu.trim().toUpperCase();
        setUrunAdi(urunAdi);
        setUrunFiyati(urunFiyati);
        setUrunStok(urunStok);
        this.indirimOrani = 0;
        urunSayaci++;
    }
    //ürünün kategorisi
    public abstract String kategori();
    //dosyaya yazılacak satır
    public abstract String dosyaSatiri();
    //yıkama bilgisi
    public abstract String yikamaTalimati();

    //ürün kodu (final olduğu için setter yok)
    public String getUrunKodu() {
        return urunKodu;
    }
    //ürün adı
    public String getUrunAdi() {
        return urunAdi;
    }
    //ad boş olamaz
    public void setUrunAdi(String urunAdi) {
        if (urunAdi == null || urunAdi.trim().isEmpty()) throw new GecersizDegerException("Ürün adı boş olamaz.");
        this.urunAdi = urunAdi.trim();
    }
    //etiket fiyatı
    public double getUrunFiyati() {
        return urunFiyati;
    }
    //fiyat aralık kontrolü yapılır
    public void setUrunFiyati(double urunFiyati) {
        if (Double.isNaN(urunFiyati) || urunFiyati <= 0 || urunFiyati > 10000) throw new GecersizDegerException("Fiyat 0 ile 10000 TL arasında olmalıdır.");
        this.urunFiyati = urunFiyati;
    }
    //stok adedi
    public int getUrunStok() {
        return urunStok;
    }
    //stok aralık kontrolü yapılır
    public void setUrunStok(int urunStok) {
        if (urunStok < 0 || urunStok > MAKS_STOK) throw new GecersizDegerException("Stok 0 ile " + MAKS_STOK + " arasında olmalıdır.");
        this.urunStok = urunStok;
    }
    //indirim oranı
    public byte getIndirimOrani() {
        return indirimOrani;
    }
    //oran 0-100 arasında olmalı
    public void setIndirimOrani(int indirimOrani) {
        if (indirimOrani < 0 || indirimOrani > 100) throw new GecersizDegerException("İndirim oranı 0 ile 100 arasında olmalıdır.");
        this.indirimOrani = (byte) indirimOrani;
    }
    //kampanya başlangıcı
    public LocalDate getKampanyaBaslangic() {
        return kampanyaBaslangic;
    }
    //başlangıç bitişten sonra olamaz
    public void setKampanyaBaslangic(LocalDate kampanyaBaslangic) {
        if (kampanyaBaslangic != null && kampanyaBitis != null && kampanyaBitis.isBefore(kampanyaBaslangic))
            throw new GecersizDegerException("Başlangıç tarihi bitişten sonra olamaz.");
        this.kampanyaBaslangic = kampanyaBaslangic;
    }
    //kampanya bitişi
    public LocalDate getKampanyaBitis() {
        return kampanyaBitis;
    }
    //bitiş başlangıçtan önce olamaz
    public void setKampanyaBitis(LocalDate kampanyaBitis) {
        if (kampanyaBitis != null && kampanyaBaslangic != null && kampanyaBitis.isBefore(kampanyaBaslangic))
            throw new GecersizDegerException("Bitiş tarihi başlangıçtan önce olamaz.");
        this.kampanyaBitis = kampanyaBitis;
    }
    //oluşturulan ürün nesnesi sayısı
    public static int getUrunSayaci() {
        return urunSayaci;
    }
    //bugünden başlayan kampanya tanımlar
    public void kampanyaTanimla(int oran, int gunSayisi) {
        LocalDate bugun = LocalDate.now();
        if (gunSayisi < 1) throw new GecersizDegerException("Kampanya en az 1 gün olmalıdır.");
        kampanyaTanimla(oran, bugun, bugun.plusDays(gunSayisi - 1));
    }
    //tarihleri verilen kampanyayı tanımlar
    public void kampanyaTanimla(int oran, LocalDate baslangic, LocalDate bitis) {
        if (baslangic == null || bitis == null) throw new GecersizDegerException("Kampanya tarihleri boş olamaz.");

        if (bitis.isBefore(baslangic)) throw new GecersizDegerException("Bitiş tarihi başlangıçtan önce olamaz.");
        setIndirimOrani(oran);
        this.kampanyaBaslangic = baslangic;
        this.kampanyaBitis = bitis;
    }
    //indirimsiz fiyat
    @Override
    public double normalFiyat() {
        return urunFiyati;
    }
    //bugün kampanya aktif mi
    @Override
    public boolean kampanyadaMi() {
        if (kampanyaBaslangic == null || kampanyaBitis == null || indirimOrani <= 0) return false;
        LocalDate bugun = LocalDate.now();
        return !bugun.isBefore(kampanyaBaslangic) && !bugun.isAfter(kampanyaBitis);
    }
    //güncel satış fiyatı
    @Override
    public double indirimliFiyat() {
        return indirimliFiyat(kampanyadaMi() ? indirimOrani : 0);
    }
    //verilen orana göre fiyat hesaplar
    public double indirimliFiyat(int oran) {
        return urunFiyati - (urunFiyati * oran / 100.0);
    }
    //stok girişi
    @Override
    public synchronized void stokArtir(int adet) {
        if (adet <= 0) throw new GecersizDegerException("Eklenecek adet pozitif olmalıdır.");
        setUrunStok(urunStok + adet);
    }
    //stok çıkışı, yetersizse hata fırlatır
    @Override
    public synchronized void stokAzalt(int adet) throws StokYetersizException {
        if (adet <= 0) {
            throw new GecersizDegerException("Düşülecek adet pozitif olmalıdır.");
        }
        if (adet > urunStok) {
            throw new StokYetersizException(urunKodu, urunStok, adet);
        }
        int kalan = urunStok - adet;
        urunStok = kalan;
    }
    //stok kritik seviyede mi
    @Override
    public boolean kritikMi() {
        return urunStok <= KRITIK_STOK;
    }
    //alt sınıfların toString çıktısında kullanılan temel bilgi
    protected String temelBilgi() {
        return String.format("%-5s %-20s %9.2f TL  stok:%5d", urunKodu, urunAdi, urunFiyati, urunStok);
    }
    //dosya satırının her üründe ortak olan kısmı
    protected String ortakAlanlar() {
        String bas = kampanyaBaslangic == null ? "-" : kampanyaBaslangic.toString();
        String bit = kampanyaBitis == null ? "-" : kampanyaBitis.toString();
        return urunKodu + "," + urunAdi.replace(",", " ") + "," + urunFiyati + "," + urunStok
                + "," + indirimOrani + "," + bas + "," + bit;
    }
    //ekranda görünecek hali
    @Override
    public String toString() {
        return temelBilgi() + (kampanyadaMi() ? "  [Kampanya %" + indirimOrani + "]" : "");
    }
    //kodu aynı olan ürünler eşit sayılır
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Urunler)) {
            return false;
        }
        Urunler diger = (Urunler) obj;
        return urunKodu.equals(diger.urunKodu);
    }
    //equals ile uyumlu olması için koddan üretilir
    @Override
    public int hashCode() {
        return urunKodu.hashCode();
    }
    //doğal sıralama ürün koduna göre
    @Override
    public int compareTo(Urunler diger) {
        return urunKodu.compareTo(diger.urunKodu);
    }
}
