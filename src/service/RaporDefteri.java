package service;

import java.util.ArrayList;
import java.util.List;

//iki thread'in de aynı anda satır yazdığı ortak rapor defteri
public class RaporDefteri {
    private final List<String> satirlar = new ArrayList<>();
    //synchronized olmasaydı iki thread aynı anda ekleme yapınca satır kaybolabilirdi
    public synchronized void satirEkle(String satir) {
        satirlar.add(satir);
    }
    //listenin kendisini değil kopyasını veriyoruz
    public synchronized List<String> getSatirlar() {
        return new ArrayList<>(satirlar);
    }
}
