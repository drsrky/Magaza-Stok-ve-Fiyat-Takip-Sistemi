package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/*
Depo generic sınıfında kullanılan T extends Urunler ile yalnızcca bu sınıfa ait alt sınıflar
türünde nesneler oluşturabiliriz.(Tisort, Pantolon gibi) Bu sayede her tür için ayrı depo
sınıfı yazmamız gerekmez.
*/
public class Depo<T extends Urunler> {
    private final List<T> liste = new ArrayList<>();
    //listeye ürün ekler
    public void ekle(T urun) {
        liste.add(urun);
    }
    //ürünü listeden siler
    public boolean sil(T oge) {
        return liste.remove(oge);
    }
    //kullanıcının girdiği kodu liste içerisinde bulma işlemini yapar.
    public T kodlaBul(String kod) {
        for (T urun : liste) {
            if (urun.getUrunKodu().equals(kod)) {
                return urun;
            }
        }
        return null;
    }
    //kodu verilen ürünün sırasını bulur
    public int indeksBul(String kod) {
        T urun = kodlaBul(kod);
        return liste.indexOf(urun);
    }
    //verilen sıradaki ürünü değiştirir
    public void guncelle(int indeks, T yeni) {
        liste.set(indeks, yeni);
    }
    //listenin değiştirilemez görünümünü verir
    public List<T> getListe() {
        return Collections.unmodifiableList(liste);
        //unmodifiableList sayesinde listeyi başka sınıfların kullanımına izin verilir ama
        //listenin değiştirilmesine izin verilmez.
    }
    //kayıt sayısı
    public int boyut() {
        return liste.size();
    }
    //deponun kısa özeti
    @Override
    public String toString() {
        return "Depo (" + liste.size() + " kayıt)";
    }
}
