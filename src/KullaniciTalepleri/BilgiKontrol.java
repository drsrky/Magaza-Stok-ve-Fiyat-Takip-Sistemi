package KullaniciTalepleri;
import Dosya.DosyaIslemleri;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class BilgiKontrol<T> {
    private T veri;
    public T getVeri() {
        return veri;
    }
    public void setVeri(T veri) {
        this.veri = veri;
    }
    public int yeniUrunKontrolEt(T veri) throws HataliUrunException  {
        String urunBilgisiOkuma = String.valueOf(veri);
        String[] urunBilgisiDizisi = new String[4];
        urunBilgisiDizisi = urunBilgisiOkuma.split(",");
    if (urunBilgisiDizisi.length != 4) {
        throw new HataliUrunException("Eksik veya fazla ürün bilgisi girdiniz.");
    }
        int kod = Integer.parseInt(urunBilgisiDizisi[0].trim());
        String isim = urunBilgisiDizisi[1].trim();
        double fiyat = Double.parseDouble(urunBilgisiDizisi[2].trim());
        int stok = Integer.parseInt(urunBilgisiDizisi[3].trim());
        if (kod <= 0) {
            throw new HataliUrunException("Ürün kodu pozitif olmalıdır!");
        }
        if (isim.isEmpty()) {
            throw new HataliUrunException("Ürün ismi boş olamaz!");
        }
        if (fiyat < 0) {
            throw new HataliUrunException("Fiyat negatif olamaz!");
        }
        if (stok < 0) {
            throw new HataliUrunException("Stok negatif olamaz!");
        }
        for (int i = 0; i < isim.length(); i++) {
            char karakter = isim.charAt(i);
            if (karakter >= '0' && karakter <= '9') {
                throw new HataliUrunException("İsim yerine rakam giremezsiniz.");
            }
        }
        if(DosyaIslemleri.urunVarMi(kod)){
            throw new HataliUrunException(urunBilgisiDizisi[0]+  " kodu ile kayıtlı ürün var!");
        }
        return kod;
    }
}



