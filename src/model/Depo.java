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
    public void ekle(T urun) {
        liste.add(urun);
    }
    public boolean sil(T oge) {
        return liste.remove(oge);
    }
    //kullanıcının girdiği kodu liste içerisinde bulma işlemini yapar
    public T kodlaBul(String kod) {
        for (T urun : liste) {
            if (urun.getUrunKodu().equals(kod)) {
                return urun;
            }
        }
        return null;
    }
    public int indeksBul(String kod) {
        T urun = kodlaBul(kod);
        return liste.indexOf(urun);
    }
    public void guncelle(int indeks, T yeni) {
        liste.set(indeks, yeni);
    }
    public List<T> getListe() {
        return Collections.unmodifiableList(liste);
        //unmodifiableList sayesinde ürün listesini başka sınıfların kullanmasına iizn verir
        //ama listenin değiştirilmesine izin verilmez.
    }
    public int boyut() {
        return liste.size();
    }
    @Override
    public String toString() {
        return "Depo (" + liste.size() + " kayıt)";
    }
}
