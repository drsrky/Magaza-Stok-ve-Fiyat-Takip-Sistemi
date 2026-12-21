package model;

import exception.GecersizDegerException;
import exception.StokYetersizException;

import java.time.LocalDate;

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

    public Urunler(String urunKodu, String urunAdi, double urunFiyati, int urunStok) {
        if (urunKodu == null || urunKodu.trim().isEmpty()) throw new GecersizDegerException("Ürün kodu boş olamaz.");
        this.urunKodu = urunKodu.trim().toUpperCase();
        setUrunAdi(urunAdi);
        setUrunFiyati(urunFiyati);
        setUrunStok(urunStok);
        this.indirimOrani = 0;
        urunSayaci++;
    }
    public abstract String kategori();
    public abstract String dosyaSatiri();
    public abstract String yikamaTalimati();

    public String getUrunKodu() {
        return urunKodu;
    }
    public String getUrunAdi() {
        return urunAdi;
    }
    public void setUrunAdi(String urunAdi) {
        if (urunAdi == null || urunAdi.trim().isEmpty()) throw new GecersizDegerException("Ürün adı boş olamaz.");
        this.urunAdi = urunAdi.trim();
    }
    public double getUrunFiyati() {
        return urunFiyati;
    }
    public void setUrunFiyati(double urunFiyati) {
        if (urunFiyati <= 0 || urunFiyati > 10000) throw new GecersizDegerException("Fiyat 0 ile 10000 TL arasında olmalıdır.");
        this.urunFiyati = urunFiyati;
    }
    public int getUrunStok() {
        return urunStok;
    }
    public void setUrunStok(int urunStok) {
        if (urunStok < 0 || urunStok > MAKS_STOK) throw new GecersizDegerException("Stok 0 ile " + MAKS_STOK + " arasında olmalıdır.");
        this.urunStok = urunStok;
    }
    public byte getIndirimOrani() {
        return indirimOrani;
    }
    public void setIndirimOrani(int indirimOrani) {
        if (indirimOrani < 0 || indirimOrani > 100) throw new GecersizDegerException("İndirim oranı 0 ile 100 arasında olmalıdır.");
        this.indirimOrani = (byte) indirimOrani;
    }
    public LocalDate getKampanyaBaslangic() {
        return kampanyaBaslangic;
    }
    public void setKampanyaBaslangic(LocalDate kampanyaBaslangic) {
        this.kampanyaBaslangic = kampanyaBaslangic;
    }
    public LocalDate getKampanyaBitis() {
        return kampanyaBitis;
    }
    public void setKampanyaBitis(LocalDate kampanyaBitis) {
        this.kampanyaBitis = kampanyaBitis;
    }
    public static int getUrunSayaci() {
        return urunSayaci;
    }
    public void kampanyaTanimla(int oran, int gunSayisi) {
        LocalDate bugun = LocalDate.now();
        kampanyaTanimla(oran, bugun, bugun.plusDays(gunSayisi));
    }
    public void kampanyaTanimla(int oran, LocalDate baslangic, LocalDate bitis) {
        if (baslangic == null || bitis == null) throw new GecersizDegerException("Kampanya tarihleri boş olamaz.");

        if (bitis.isBefore(baslangic)) throw new GecersizDegerException("Bitiş tarihi başlangıçtan önce olamaz.");
        setIndirimOrani(oran);
        this.kampanyaBaslangic = baslangic;
        this.kampanyaBitis = bitis;
    }
    @Override
    public double normalFiyat() {
        return urunFiyati;
    }
    @Override
    public boolean kampanyadaMi() {
        if (kampanyaBaslangic == null || kampanyaBitis == null || indirimOrani <= 0) return false;
        LocalDate bugun = LocalDate.now();
        return !bugun.isBefore(kampanyaBaslangic) && !bugun.isAfter(kampanyaBitis);
    }
    @Override
    public double indirimliFiyat() {
        return indirimliFiyat(kampanyadaMi() ? indirimOrani : 0);
    }
    public double indirimliFiyat(int oran) {
        return urunFiyati - (urunFiyati * oran / 100.0);
    }
    @Override
    public synchronized void stokArtir(int adet) {
        if (adet <= 0) throw new GecersizDegerException("Eklenecek adet pozitif olmalıdır.");
        setUrunStok(urunStok + adet);
    }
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
    @Override
    public boolean kritikMi() {
        return urunStok <= KRITIK_STOK;
    }
    protected String temelBilgi() {
        return String.format("%-5s %-20s %9.2f TL  stok:%5d", urunKodu, urunAdi, urunFiyati, urunStok);
    }
    protected String ortakAlanlar() {
        String bas = kampanyaBaslangic == null ? "-" : kampanyaBaslangic.toString();
        String bit = kampanyaBitis == null ? "-" : kampanyaBitis.toString();
        return urunKodu + "," + urunAdi.replace(",", " ") + "," + urunFiyati + "," + urunStok
                + "," + indirimOrani + "," + bas + "," + bit;
    }
    @Override
    public String toString() {
        return temelBilgi() + (kampanyadaMi() ? "  [Kampanya %" + indirimOrani + "]" : "");
    }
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
    @Override
    public int hashCode() {
        return urunKodu.hashCode();
    }
    @Override
    public int compareTo(Urunler diger) {
        return urunKodu.compareTo(diger.urunKodu);
    }
}