package model;

import exception.GecersizDegerException;
import util.FormatDuzenleyici;
import java.time.LocalDateTime;

//tek bir satış kaydını tutan sınıf
public class Satis {
    private static long sayac;
    private final long satisNo;
    private final String urunKodu;
    private int adet;
    private double toplamTutar;
    private final LocalDateTime tarih;
    //yeni satış için numara ve tarih otomatik verilir
    public Satis(String kod, int adet, double tutar) {
        this(++sayac, kod, adet, tutar, LocalDateTime.now().withNano(0));
        //withNano(0) ile LocalDateTime.now()'daki nanosaniye bilgisi silinir.
        //this ifadesi ile constructor chaining yaptık.
        //bu sayede iki constructorımızı ayrı ayrı yazmak yerine biri ile çağırıyoruz.
    }
    //dosyadan okunan satış için kullanılır
    public Satis(long no, String kod, int adet, double tutar, LocalDateTime tarih) {
        this.satisNo=no;
        this.urunKodu=kod;
        this.tarih=tarih;
        setAdet(adet);
        setToplamTutar(tutar);
        if(no>sayac) sayac=no;
    }
    //satış numarası
    public long getSatisNo(){
        return satisNo;
    }
    //satılan ürünün kodu
    public String getUrunKodu(){
        return urunKodu;
    }
    //satılan adet
    public int getAdet(){
        return adet;
    }
    //adet pozitif olmalı
    public void setAdet(int adet){
        if(adet<=0) throw new GecersizDegerException("Satış adedi pozitif olmalıdır.");
        this.adet=adet;
    }
    //satışın toplam tutarı
    public double getToplamTutar(){
        return toplamTutar;
    }
    //tutar negatif olamaz
    public void setToplamTutar(double tutar){
        if(tutar<0) throw new GecersizDegerException("Tutar negatif olamaz.");
        this.toplamTutar=tutar;}
    //satış tarihi
    public LocalDateTime getTarih(){
        return tarih;
    }
    //dosyaya yazılacak satırı hazırlar
    public String dosyaSatiri(){
        return satisNo+","+urunKodu+","+adet+","+toplamTutar+","+tarih;}
    //ekranda görünecek hali
    @Override
    public String toString(){
        return String.format("#%d | %s | %s x%d | %.2f TL",satisNo, FormatDuzenleyici.tarihSaatYaz(tarih),urunKodu,adet,toplamTutar);
    }
}
