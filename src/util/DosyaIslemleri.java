package util;

import exception.HataliUrunException;
import model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

//dosya okuma ve yazma işlemlerinin yapıldığı sınıf
public class DosyaIslemleri {
    private static final String KLASOR=veriKlasorunuBul();
    //dosya yollarını oluşturuyoruz
    private static final String URUN_DOSYASI=KLASOR+File.separator+"urunler.txt";
    private static final String SATIS_DOSYASI=KLASOR+File.separator+"satislar.txt";
    private static final String HAREKET_DOSYASI=KLASOR+File.separator+"stok_hareketleri.txt";
    private DosyaIslemleri(){}
    //bu sınıftan nesne oluşturulmasını engelliyoruz
    public static String veriKlasorunuBul(){
        //önce programın çalıştırıldığı klasöre ve yakınındaki klasörlere bakıyoruz
        List<File> adaylar=new ArrayList<>();
        adaylar.add(new File("veri"));
        adaylar.add(new File("../veri"));
        adaylar.add(new File("src/veri"));
        //bir üstteki klasör açıldıysa veri klasörü alt klasörlerden birinde olur
        File[] altKlasorler=new File(".").listFiles(File::isDirectory);
        if(altKlasorler!=null)
            for(File alt:altKlasorler) adaylar.add(new File(alt,"veri"));
        //son olarak derlenen sınıfların bulunduğu yerden yukarı doğru arıyoruz
        try{
            File konum=new File(DosyaIslemleri.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            while(konum!=null){
                adaylar.add(new File(konum,"veri"));
                konum=konum.getParentFile();
            }
        }
        catch(Exception e){
            System.out.println("Program konumu bulunamadı.");
        }
        //içi dolu ürün dosyası olan klasöre öncelik veriyoruz
        for(File klasor:adaylar)
            if(new File(klasor,"urunler.txt").length()>0) return klasor.getPath();
        for(File klasor:adaylar)
            if(new File(klasor,"urunler.txt").isFile()) return klasor.getPath();
        return "veri";
    }
    //ürünleri dosyadan okur
    public static List<Urunler> urunleriOku(){
        if(!FormatDuzenleyici.uzantiBul(URUN_DOSYASI).equals("txt")){
            System.out.println("Ürün dosyası .txt olmalı.");
            return new ArrayList<>();
        }
        List<Urunler> liste=new ArrayList<>();
        boolean hataVar=false;
        try(BufferedReader br=new BufferedReader(new FileReader(URUN_DOSYASI,StandardCharsets.UTF_8))){
            String satir;
            while((satir=br.readLine())!=null){
                if(satir.trim().isEmpty()) continue;
                try{
                    liste.add(satirlariOku(satir));
                }
                catch(HataliUrunException e){
                    hataVar=true;
                    System.out.println("Ürün satırı atlandı: "+e.getMessage());
                }
                catch(Exception e){
                    hataVar=true;
                    System.out.println("Bozuk ürün satırı atlandı: "+e.getMessage());
                }
            }
        }
        catch(IOException e){
            hataVar=true;
            System.out.println("Ürün dosyası okunamadı: "+e.getMessage());
        }
        finally{
            //okuma başarılı da olsa hatalı da olsa burası çalışır
            if(hataVar) urunDosyasiniYedekle();
            System.out.println(liste.size()+" ürün dosyadan okundu: "+new File(URUN_DOSYASI).getAbsolutePath());
        }
        return liste;
    }
    //hatalı satırlar sonraki kayıtta silinmesin diye dosyanın kopyasını alıyoruz
    public static void urunDosyasiniYedekle(){
        File asil=new File(URUN_DOSYASI);
        if(!asil.exists()) return;
        try{
            Files.copy(asil.toPath(),new File(KLASOR,"urunler_yedek.txt").toPath(),StandardCopyOption.REPLACE_EXISTING);
        }
        catch(IOException e){
            System.out.println("Yedek alınamadı: "+e.getMessage());
        }
    }
    //bir satırı uygun ürün nesnesine çevirir
    private static Urunler satirlariOku(String satir)throws HataliUrunException{
        String[] bilgi= FormatDuzenleyici.satiriBol(satir);
        if(bilgi.length<10) throw new HataliUrunException("Ürün alanları eksik.");
        double fiyat=Double.parseDouble(bilgi[3]);
        int stok=Integer.parseInt(bilgi[4]);
        int indirim=Integer.parseInt(bilgi[5]);
        Urunler urun;
        switch(bilgi[0].toUpperCase()){
            case "TISORT": if(bilgi.length!=12) throw new HataliUrunException("Tişört alan sayısı hatalı.");
            urun=new Tisort(bilgi[1],bilgi[2],fiyat,stok,bilgi[8],bilgi[9],bilgi[10],bilgi[11]);break;
            case "GOMLEK": if(bilgi.length!=12) throw new HataliUrunException("Gömlek alan sayısı hatalı.");
            urun=new Gomlek(bilgi[1],bilgi[2],fiyat,stok,bilgi[8],bilgi[9],bilgi[10],bilgi[11]);break;
            case "PANTOLON": case "ETEK": if(bilgi.length!=10)throw new HataliUrunException("Alt giyim alan sayısı hatalı.");
            urun=bilgi[0].equalsIgnoreCase("ETEK")?new Etek(bilgi[1],bilgi[2],fiyat,stok,bilgi[8],bilgi[9]):new Pantolon(bilgi[1],bilgi[2],fiyat,stok,bilgi[8],bilgi[9]);break;
            default:throw new HataliUrunException("Bilinmeyen ürün türü: "+bilgi[0]);
        }
        if(!bilgi[6].equals("-")&&!bilgi[7].equals("-"))urun.kampanyaTanimla(indirim,LocalDate.parse(bilgi[6]),LocalDate.parse(bilgi[7]));
        return urun;
    }
// bilgi[0]: Ürün türü (TISORT, GOMLEK, PANTOLON, ETEK)
// bilgi[1]: Ürün kodu
// bilgi[2]: Ürün adı
// bilgi[3]: Ürün fiyatı
// bilgi[4]: Stok miktarı
// bilgi[5]: İndirim oranı
// bilgi[6]: Kampanya başlangıç tarihi
// bilgi[7]: Kampanya bitiş tarihi
// bilgi[8]: Beden
// bilgi[9]: Mevsim veya ürün türüne ait özellik
// bilgi[10]: Kumaş türü (Tişört ve gömlekte)
// bilgi[11]: Kol veya yaka tipi (Tişört ve gömlekte) şeklinde yazılır.
    //ürünlerin tamamını dosyaya yazar
    public static void urunleriYaz(List<? extends Urunler> urunler){
        new File(KLASOR).mkdirs();
        try(BufferedWriter bw=new BufferedWriter(new FileWriter(URUN_DOSYASI,StandardCharsets.UTF_8))){
            for(Urunler urun:urunler){
                bw.write(urun.dosyaSatiri());
                bw.newLine();
            }
        }
        catch(IOException e){
            System.out.println("Ürün kaydı yazılamadı: "+e.getMessage());
        }
    }
    //satış kayıtlarını okur
    public static List<Satis> satislariOku(){
        List<Satis> satisListesi=new ArrayList<>();
        File dosya=new File(SATIS_DOSYASI);
        if(!dosya.exists())return satisListesi;
        try(Scanner scanner=new Scanner(dosya,StandardCharsets.UTF_8)){
            while(scanner.hasNextLine())
            {
                String satir=scanner.nextLine().trim();
                if(satir.isEmpty()) continue;
                try{
                    String[] bilgi= FormatDuzenleyici.satiriBol(satir);
                    satisListesi.add(new Satis(Long.parseLong(bilgi[0]),bilgi[1],Integer.parseInt(bilgi[2]),Double.parseDouble(bilgi[3]),LocalDateTime.parse(bilgi[4])));
                }
                catch(RuntimeException e) {
                    System.out.println("Hatalı satış kaydı atlandı.");
                }
            }
        }
        catch(IOException e) {
            System.out.println("Satış dosyası okunamadı.");
        }
        return satisListesi;
    }
    //yeni satışı dosyanın sonuna ekler
    public static void satisYaz(Satis s){
        new File(KLASOR).mkdirs();
        //mkdirs() metodu klasör yoksa klasörü oluşturur varsa dosyaları silmez
        try(BufferedWriter bw=new BufferedWriter(new FileWriter(SATIS_DOSYASI,StandardCharsets.UTF_8,true))){
            bw.write(s.dosyaSatiri());
            bw.newLine();
        }
        catch(IOException e){
            System.out.println("Satış kaydedilemedi: "+e.getMessage());
        }
    }
    //stok hareketlerini okur
    public static List<StokHareketi> hareketleriOku(){
        List<StokHareketi> hareketListesi=new ArrayList<>();
        File dosya=new File(HAREKET_DOSYASI);
        if(!dosya.exists()) return hareketListesi;
        try(Scanner scanner=new Scanner(dosya,StandardCharsets.UTF_8)){
            while(scanner.hasNextLine()){
                String satir=scanner.nextLine().trim();
                if(satir.isEmpty())continue;
                String[] bilgi= FormatDuzenleyici.satiriBol(satir);
                try{
                    int n=Integer.parseInt(bilgi[2]);
                    int a=Integer.parseInt(bilgi[3]);
                    int b=Integer.parseInt(bilgi[4]);
                    LocalDateTime tarih=LocalDateTime.parse(bilgi[5]);
                    hareketListesi.add(bilgi[0].equals("GIRIS")?new StokGirisi(bilgi[1],n,a,b,tarih):new StokCikisi(bilgi[1],n,a,b,tarih));
                }
                catch(RuntimeException e){
                    System.out.println("Hatalı stok hareketi atlandı.");
                }
            }
        }
        catch(IOException e){
            System.out.println("Stok hareket dosyası okunamadı.");
        }
        return hareketListesi;
    }
    //stok hareketlerini dosyaya yazar
    public static void hareketleriYaz(List<StokHareketi> satir){
        new File(KLASOR).mkdirs();
        try(BufferedWriter bw=new BufferedWriter(new FileWriter(HAREKET_DOSYASI,StandardCharsets.UTF_8))){
            for(StokHareketi hareket:satir){
                bw.write(hareket.dosyaSatiri());
                bw.newLine();
            }
        }
        catch(IOException e){
            System.out.println("Stok hareketleri kaydedilemedi: "+e.getMessage());
        }
    }
}
