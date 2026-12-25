package model;

import util.FormatDuzenleyici;
import java.time.LocalDateTime;

//stok giriş ve çıkışlarının ortak üst sınıfı
public abstract class StokHareketi {
    private final String urunKodu;
    private final int miktar;
    private final int oncekiStok;
    private final int sonrakiStok;
    private final LocalDateTime tarih;
    //yeni hareket için tarih şu an alınır
    protected StokHareketi(String kod,int miktar,int onceki,int sonraki){
        this(kod,miktar,onceki,sonraki,LocalDateTime.now().withNano(0));
        //tekrardan constructor chaining yapılmıştır.
    }
    //dosyadan okunan hareketlerde tarih dışarıdan verilir
    protected StokHareketi(String kod,int miktar,int onceki,int sonraki,LocalDateTime tarih){
        this.urunKodu=kod;
        this.miktar=miktar;
        this.oncekiStok=onceki;
        this.sonrakiStok=sonraki;
        this.tarih=tarih;
    }
    //dosyaya yazılan işlem türü
    public abstract String islemTuru();
    //işlemin kısa açıklaması
    public abstract String islemAciklamasi();
    //ürün kodu
    public String getUrunKodu(){
        return urunKodu;
    }
    //hareket miktarı
    public int getMiktar(){
        return miktar;
    }
    //işlemden önceki stok
    public int getOncekiStok(){
        return oncekiStok;
    }
    //işlemden sonraki stok
    public int getSonrakiStok(){
        return sonrakiStok;
    }
    //işlem tarihi
    public LocalDateTime getTarih(){
        return tarih;
    }
    //hareketin kısa özeti
    public String kisaBilgi(){
        return urunKodu + " / " + islemTuru() + " / " + miktar;
    }
    //stok arttıysa true döner
    public boolean stokArttiMi(){
        return sonrakiStok > oncekiStok;
    }
    //dosyaya yazılacak satır
    public String dosyaSatiri(){
        return islemTuru()+","+urunKodu+","+miktar+","+oncekiStok+","+sonrakiStok+","+tarih;
    }
    //ekranda görünecek hali
    @Override
    public String toString(){
        return FormatDuzenleyici.tarihSaatYaz(tarih)+" | "+urunKodu+" | "+islemTuru()+" | "+miktar+" adet | "+oncekiStok+" -> "+sonrakiStok;
    }
}
