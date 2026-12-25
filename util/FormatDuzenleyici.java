package util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

//ekran ve dosya biçimlendirme işlemleri
public class FormatDuzenleyici {
    private static final DateTimeFormatter TARIH = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final DateTimeFormatter TARIH_SAAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    //nesne oluşturulmasın diye private
    private FormatDuzenleyici() {
    }
    //tarihi gün.ay.yıl olarak yazar
    public static String tarihYaz(LocalDate tarih) {
        return tarih == null ? "-" : tarih.format(TARIH);
    }
    //tarihi saatle birlikte yazar
    public static String tarihSaatYaz(LocalDateTime tarih) {
        return tarih == null ? "-" : tarih.format(TARIH_SAAT);
    }
    //ürün kodu kurallara uyuyor mu
    public static boolean kodGecerliMi(String kod) {
        if (kod == null) {
            return false;
        }
        String bilgi = kod.trim();
        return bilgi.length() >= 3 && bilgi.length() <= 8 && Character.isLetter(bilgi.charAt(0)) && !bilgi.contains(" ") && !bilgi.contains(",");
    }
    //ilk harfi büyük diğerlerini küçük yapar
    public static String adDuzenle(String ad) {
        String bilgi = ad.trim().replace(",", " ");
        if (bilgi.isEmpty()) {
            return bilgi;
        }
        return bilgi.substring(0, 1).toUpperCase() + bilgi.substring(1).toLowerCase();
    }
    //büyük küçük harfe bakmadan arama yapar
    public static boolean adIcerir(String ad, String aranan) {
        return ad.toLowerCase().contains(aranan.toLowerCase().trim());
    }
    //dosya uzantısını verir
    public static String uzantiBul(String yol) {
        int nokta = yol.lastIndexOf('.');
        return nokta < 0 ? "" : yol.substring(nokta + 1);
    }
    //satırı virgülden ayırıp boşlukları temizler
    public static String[] satiriBol(String satir) {
        String[] parcalar = satir.split(",");
        for (int i = 0; i < parcalar.length; i++) {
            parcalar[i] = parcalar[i].trim();
        }
        return parcalar;
    }
    //herhangi bir koleksiyonu numaralı yazdıran generic metot
    public static <E> void listeYaz(Collection<E> koleksiyon) {
        int sira = 1;
        for (E oge : koleksiyon) {
            System.out.println(sira + ") " + oge);
            sira++;
        }
    }
}
