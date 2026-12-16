package Dosya;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
public class DosyaIslemleri {
    private static final String DOSYA_YOLU="src/Dosya/urunler.txt";
    public boolean urunVarMi(String urunKodu) {
        File dosya = new File(DOSYA_YOLU);
        if (!dosya.exists()) {
            return false;
        }
        try (BufferedReader okuyucu = new BufferedReader(new FileReader(DOSYA_YOLU))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                if (satir.trim().isEmpty()) continue;
                String parcalar[] = satir.split(",");
                if (parcalar[0].trim().equals(urunKodu.trim())) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Kontrol sıarsında hata oluştu: " + e.getMessage());
        }
        return false;
    }

    public void dosyaYazma(String veri){
        String urunKodu = veri.split(",")[0];
        if(urunVarMi(urunKodu)){
            System.out.println("Ürün kodu zaten kayıtlı tekrar eklenmedi.");
            return;
        }
        try(BufferedWriter yazici=new BufferedWriter(new FileWriter(DOSYA_YOLU,true))){
            yazici.write(veri);
            yazici.newLine();
            System.out.println("Ürünler başarıyla kaydedildi.");

        }catch(IOException e){
            System.out.println("Dosya işleminde hata ile karşılaşıldı: "+e.getMessage());
        }
    }
    public void dosyaOkuma(){
        try(BufferedReader okuyucu=new BufferedReader(new FileReader(DOSYA_YOLU))){
            String satir;
            while((satir=okuyucu.readLine())!=null){
                if (satir.trim().isEmpty()) continue; // boş satırı atla
                System.out.println(satir);
            }
        }catch(IOException e){
            System.out.println("Dosya okuma işleminde hata ile karşılaşıldı: "+e.getMessage());
        }
    }
}