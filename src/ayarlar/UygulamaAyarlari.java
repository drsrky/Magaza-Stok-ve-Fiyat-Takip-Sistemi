package service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

//şifre gibi uygulama ayarlarını tutan Singleton sınıf
public final class UygulamaAyarlari {
    private static final String DOSYA = util.DosyaIslemleri.veriKlasorunuBul() + File.separator + "ayarlar.txt";
    //File.separator ile  dosya alanının veri/ayarlar.txt ' i göstermesini sağlıyoruz.
    private static final UygulamaAyarlari INSTANCE = new UygulamaAyarlari();
    private String sifre;
    //açılışta şifre dosyadan okunur
    private UygulamaAyarlari() {
        try {
            Path yol = Path.of(DOSYA);
            if (Files.exists(yol) && !Files.readString(yol).trim().isEmpty()) sifre = Files.readString(yol).trim();
            else {
                Files.createDirectories(yol.getParent());
                //createDirectories ile klasör oluşturup
                //getParent() ile dosyanın bulunduğu yolu alıyor.
                sifre = "1234";
                Files.writeString(yol, sifre);
            }
        }
        catch (IOException e) {
            sifre = "1234";
            System.out.println("Ayar dosyası okunamadı; varsayılan parola kullanılıyor.");
        }
    }
    //tek nesneyi döndürür
    public static UygulamaAyarlari getInstance() {
        return INSTANCE;
    }
    //girilen şifre doğru mu kontrol eder
    public boolean parolaDogruMu(String girilen) {
        return sifre.equals(girilen);
    }
    //eski şifre doğruysa yenisini dosyaya yazar
    public boolean parolaDegistir(String eski, String yeni) {
        if (!parolaDogruMu(eski) || yeni == null || yeni.length() < 4) return false;
        try {
            Files.writeString(Path.of(DOSYA), yeni);
            sifre = yeni;
            return true;
        }
        catch (IOException e) {
            return false;
        }
    }
}
