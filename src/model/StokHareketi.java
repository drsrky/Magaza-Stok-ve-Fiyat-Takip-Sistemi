package model;

import java.time.LocalDateTime;

public abstract class StokHareketi {
    private final String urunKodu;
    private final int miktar;
    private final int oncekiStok;
    private final int sonrakiStok;
    private final LocalDateTime tarih;
    protected StokHareketi(String kod,int miktar,int onceki,int sonraki){
        this(kod,miktar,onceki,sonraki,LocalDateTime.now().withNano(0));
        //tekradan consturactor chaining yapılmıştır.
    }
    protected StokHareketi(String kod,int miktar,int onceki,int sonraki,LocalDateTime tarih){
        this.urunKodu=kod;
        this.miktar=miktar;
        this.oncekiStok=onceki;
        this.sonrakiStok=sonraki;
        this.tarih=tarih;
    }
    public abstract String islemTuru();
    public abstract String islemAciklamasi();
    public String getUrunKodu(){
        return urunKodu;
    }
    public int getMiktar(){
        return miktar;
    }
    public int getOncekiStok(){
        return oncekiStok;
    }
    public int getSonrakiStok(){
        return sonrakiStok;
    }
    public LocalDateTime getTarih(){
        return tarih;
    }
    public String kisaBilgi(){
        return urunKodu + " / " + islemTuru() + " / " + miktar;
    }
    public boolean stokArttiMi(){
        return sonrakiStok > oncekiStok;
    }
    public String dosyaSatiri(){
        return islemTuru()+","+urunKodu+","+miktar+","+oncekiStok+","+sonrakiStok+","+tarih;
    }
    @Override
    public String toString(){
        return tarih+" | "+urunKodu+" | "+islemTuru()+" | "+miktar+" adet | "+oncekiStok+" -> "+sonrakiStok;
    }
}
