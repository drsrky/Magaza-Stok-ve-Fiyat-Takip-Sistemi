package Dosya;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
public abstract class DosyaIslemleri {
    private static final String DOSYA_YOLU="src/Dosya/urunler.txt";
    public static boolean urunVarMi(int urunKodu) {
        File dosya = new File(DOSYA_YOLU);
        if (!dosya.exists()) {
            return false;
        }
        try (BufferedReader okuyucu = new BufferedReader(new FileReader(DOSYA_YOLU))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                if (satir.trim().isEmpty()) continue;
                String[] parcalar = satir.split(",");
                if (parcalar.length < 1 || parcalar[0].trim().equals("null")) {
                    continue;
                }
                try {
                    if (Integer.parseInt(parcalar[0].trim()) == urunKodu) {
                        return true;
                    }
                } catch (NumberFormatException e) {
                    continue;
                }
            }
        } catch (IOException e) {
            System.out.println("Kontrol sırasında hata oluştu: " + e.getMessage());
        }
        return false;
    }

    public static <T> void dosyaYazma(T veri){
        try(BufferedWriter yazici=new BufferedWriter(new FileWriter(DOSYA_YOLU,true))){
            yazici.write(String.valueOf(veri));
            yazici.newLine();
            System.out.println("Ürünler başarıyla kaydedildi.");
        }catch(IOException e){
            System.out.println("Dosya işleminde hata ile karşılaşıldı: "+e.getMessage());
        }
    }
    public static void dosyaOkuma(){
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