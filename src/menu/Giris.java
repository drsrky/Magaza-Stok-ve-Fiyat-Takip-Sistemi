package menu;

import exception.*;
import model.*;
import service.*;
import util.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
//Giriş Ekranı
public class Giris {
    // Ürün, satış ve stok verilerine erişilen tek nesne (Singleton)
    private final MagazaDeposu depo=MagazaDeposu.getInstance();
    //Şifre Kontrolü
    public void baslat(){
        System.out.println("Mağaza Fiyat ve Stok Takip Sistemine Hoş Geldiniz");
        boolean girdi=false;
        int hak=3;
        do{
            String parola=Okuyucu.metinOku("Giriş için şifre giriniz: ");
            if(UygulamaAyarlari.getInstance().parolaDogruMu(parola)) {
                girdi=true;
            }
            else{
                hak--;System.out.println("Şifre hatalı. Kalan hakkınız: "+hak);
            }
        }
        while(!girdi && hak>0);
        if(!girdi){
            System.out.println("Giriş başarısız.");
            return;
        }
        System.out.println("Giriş başarılı.");
        menuDongusu();
    }
    //Yapılabilecek İşlemler Listesi
    private void menuYazdir(){
        System.out.println("Ana Menü");
        System.out.println("1 - Ürünleri listeleme\n2 - Yeni ürün ekleme\n3 - Ürün silme" +
                "\n4 - Ürün fiyatını güncelleme\n5 - Stok girişi / çıkışı\n6 - Kampanya tanımlama" +
                "\n7 - İndirim tarihlerini görüntüleme \n8 - Satış kaydı oluşturma\n9 - Ürün ara ve detayları görme" +
                "\n10 - Kategori bazlı rapor\n11 - Satış geçmişi\n12 - Stok hareketleri\n13 - Genel envanter raporu" +
                "\n14 - Şifre değiştirme\n15 - Ürün bilgilerini güncelleme\n0 - Çıkış");
    }
    //Yapılacak İşlemin Seçimi
    private void menuDongusu(){
        boolean devam=true;
        while(devam){
            menuYazdir();
            int secim=Okuyucu.tamSayiOku("Yapmak istediğiniz işlemi seçiniz: ");
            try{
                switch(secim){
        case 1:urunListele();break;
        case 2:urunEkle();break;
        case 3:urunSil();break;
        case 4:fiyatGuncelle();break;
        case 5:stokGuncelle();break;
        case 6:kampanyaTanimla();break;
        case 7:indirimTarihleri();break;
        case 8:satisYap();break;
        case 9:urunAra();break;
        case 10:kategoriOzeti();break;
        case 11:satisGecmisi();break;
        case 12:stokHareketleri();break;
        case 13:
            depoRaporu();break;
        case 14:parolaDegistir();break;
        case 15:urunBilgisiGuncelle();break;
        case 0:depo.kaydet();
        System.out.println("Veriler kaydedildi.");
        devam=false;
        break;
        default:System.out.println("Geçersiz seçim.");
                }
            }
        catch(HataliUrunException e){
                System.out.println("Ürün hatası: "+e.getMessage());
            }
            catch(StokYetersizException e){
                System.out.println("Stok hatası: "+e.getMessage());
                System.out.println("Eksik adet: "+(e.getIstenenAdet()-e.getMevcutStok())+" | En fazla "+e.getMevcutStok()+" adet çıkış yapılabilir.");
            }
            catch(GecersizDegerException e){
                System.out.println("Geçersiz değer: "+e.getMessage());
            }
            //Öngörülemeyecek hataların yakalanması için eklendi.
            //Özel hataları engellememesi için en alta koyduk.
            catch(Exception e){System.out.println("İşlem tamamlanamadı: "+e.getMessage());
            }
        }
    }
    //Ürünleri seçime göre listeleyen metot
    private void urunListele(){
        System.out.println("Ürünleri hangisine göre sıralamak istersiniz? \n1-Kod 2-Ad 3-Fiyat 4-Stok");
        int secim=Okuyucu.sinirliSayiOku("Seçiminiz: ",1,4);
        FormatDuzenleyici.listeYaz(depo.siraliListe(SiralamaIslemleri.sec(secim)));
        System.out.println("\n"+depo.urunSayisi()+" tane ürün listeleniyor.");
    }
    //Yeni ürün ekleme metodu
    private void urunEkle()throws HataliUrunException{
        System.out.println("Tür: 1-Tişört 2-Gömlek 3-Pantolon 4-Etek");
        int secim=Okuyucu.sinirliSayiOku("Seçiminiz: ",1,4);
        String kod=Okuyucu.metinOku("Ürün kodu: ").toUpperCase();
        if(!FormatDuzenleyici.kodGecerliMi(kod)) throw new HataliUrunException("Ürün kodu 3-8 karakter olmalı ve harfle başlamalı.");
        if(depo.urunBul(kod)!=null) throw new HataliUrunException(kod+" zaten kayıtlı.");
        String ad= FormatDuzenleyici.adDuzenle(Okuyucu.metinOku("Ürün adı: "));
        double fiyat=Okuyucu.ondalikOku("Fiyat (TL): ");
        //tişörtte yalnızca beden sorularak varsayılan değerlerle hızlı kayıt yapılabilir
        if(secim==1 && Okuyucu.evetMi("Hızlı ekleme yapılsın mı? (stok 0, Yaz, Pamuk, Kısa kol)")){
            depo.urunEkle(new Tisort(kod,ad,fiyat,bedenOku()));
            System.out.println("Ürün eklendi.");
            return;
        }
        int stok=Okuyucu.tamSayiOku("Stok adedi: ");
        Urunler urun;
        if(secim>=3){
            String beden=bedenOku();
            String kumas=Okuyucu.metinOku("Kumaş: ");
            urun=secim==3?new Pantolon(kod,ad,fiyat,stok,beden,kumas):new Etek(kod,ad,fiyat,stok,beden,kumas);
        }
        else{
            String beden=bedenOku();
            String sezon=Okuyucu.metinOku("Sezon: ");
            String kumas=Okuyucu.metinOku("Kumaş: ");
            if(secim==1) urun=new Tisort(kod,ad,fiyat,stok,beden,sezon,kumas,Okuyucu.metinOku("Kol tipi: "));
            else urun=new Gomlek(kod,ad,fiyat,stok,beden,sezon,kumas,Okuyucu.metinOku("Yaka tipi: "));
        }
        depo.urunEkle(urun);
        System.out.println("Ürün eklendi.");
    }
    //geçerli bedenleri gösterip kullanıcıdan beden alır
    private String bedenOku(){
        System.out.println("Bedenler: XS, S, M, L, XL, XXL");
        return Okuyucu.metinOku("Beden: ").toUpperCase();
    }
    //Kodu girilen ürünü onay aldıktan sonra silen metot
    private void urunSil()throws HataliUrunException{
        String kod=Okuyucu.metinOku("Silinecek ürün kodu: ").toUpperCase();
        if(Okuyucu.evetMi(kod+" silinsin mi?")){
            depo.urunSil(kod);
            System.out.println("Ürün silindi.");
        }
    }
    //Kodu girilen ürünün fiyatını değiştiren metot
    private void fiyatGuncelle()throws HataliUrunException{
        String kod=Okuyucu.metinOku("Ürün kodu: ");
        depo.fiyatGuncelle(kod,Okuyucu.ondalikOku("Yeni fiyat: "));
        System.out.println("Fiyat güncellendi. Eski fiyat: "+depo.eskiFiyat(kod)+" TL");
    }
    // Ürüne stok girişi veya çıkışı yapıp yeni stoğu görmemizi sağlayan metot
    private void stokGuncelle()throws Exception{
        String kod=Okuyucu.metinOku("Ürün kodu: ");
        int islem=Okuyucu.sinirliSayiOku("1-Stok girişi 2-Stok çıkışı: ",1,2);
        int adet=Okuyucu.tamSayiOku("Adet: ");
        depo.stokHareketi(kod,adet,islem==1);
        Urunler urun=depo.urunBul(kod);
        System.out.println("Stok güncellendi. Yeni stok: "+urun.getUrunStok());
    }
    //Önerilen indirimi gösterip girilen oran ve süreyle kampanya tanımlayıp kaydeden metot
    private void kampanyaTanimla()throws HataliUrunException{
        String kod=Okuyucu.metinOku("Ürün kodu: ");
        Urunler urun=depo.urunBul(kod);
        if(urun==null)throw new HataliUrunException("Ürün bulunamadı.");
        System.out.println(HesaplamaIslemleri.indirimTablosuMetni());
        System.out.println(urun.getUrunKodu()+" kodlu ürün için önerilen indirim oranı: %"+ HesaplamaIslemleri.onerilenIndirim(urun.normalFiyat()));
        int oran=Okuyucu.sinirliSayiOku("İndirim oranı (%): ",0,100);
        int gun=Okuyucu.sinirliSayiOku("Kaç gün: ",1,365);
        urun.kampanyaTanimla(oran,gun);
        depo.kaydet();
        System.out.println("İndirimli fiyat: "+HesaplamaIslemleri.yuvarla(urun.indirimliFiyat())+" TL");
    }
    //tanımlı kampanyaları tarih ve durumlarıyla listeler
    private void indirimTarihleri(){
        boolean var=false;
        for(Urunler urun:depo.getUrunler())
            if(urun.getKampanyaBaslangic()!=null){
            var=true;
            String durum=LocalDate.now().isBefore(urun.getKampanyaBaslangic())?"Başlamadı":LocalDate.now().isAfter(urun.getKampanyaBitis())?"Sona erdi":"Aktif";
            System.out.println(urun.getUrunKodu()+" | %"+urun.getIndirimOrani()+" | "+ FormatDuzenleyici.tarihYaz(urun.getKampanyaBaslangic())+" - "+ FormatDuzenleyici.tarihYaz(urun.getKampanyaBitis())+" | "+durum);
            }
        if(!var) System.out.println("Tanımlı kampanya yok.");
    }
    //kod ve adet alıp satış kaydı oluşturur
    private void satisYap()throws HataliUrunException,StokYetersizException{
        String kod=Okuyucu.metinOku("Ürün kodu: ");
        int adet=Okuyucu.tamSayiOku("Adet: ");
        System.out.println("Satış kaydedildi: "+depo.satisYap(kod,adet));
    }
    //koda ya da ada göre ürün arayıp detaylarını yazdırır
    private void urunAra(){
        String aranan=Okuyucu.metinOku("Kod veya ürün adı: ");
        boolean bulundu=false;
        for(Urunler urun:depo.getUrunler())
            if(urun.getUrunKodu().equalsIgnoreCase(aranan)|| FormatDuzenleyici.adIcerir(urun.getUrunAdi(),aranan)){
                bulundu=true;
                System.out.println(urun);
                //interface türünden referans ile fiyat bilgisine erişiyoruz
                FiyatHesaplanabilir fiyat=urun;
                System.out.println("Bakım: "+urun.yikamaTalimati()+" | Güncel fiyat: "+HesaplamaIslemleri.yuvarla(fiyat.indirimliFiyat())+" TL");
                //ürün üst giyim mi alt giyim mi kontrol edilip ona özel bilgiler yazdırılır
                if(urun instanceof UstGiyim){
                    UstGiyim x=(UstGiyim)urun;System.out.println("Beden: "+x.getBeden()+" | Sezon: "+x.getSezon());
                    System.out.println("Kumaş: "+x.kumasBilgisi()+" | Kesim: "+x.kesimBilgisi());
                    bakimYaz(x);
                }
                else if(urun instanceof AltGiyim){
                    AltGiyim x=(AltGiyim)urun;
                    System.out.println("Beden: "+x.getBeden()+" | Kumaş: "+x.kumasBilgisi()+" | Kesim: "+x.kesimBilgisi());
                    bakimYaz(x);
                }
            }
        if(!bulundu)System.out.println("Ürün bulunamadı.");
    }
    //üst ya da alt giyim fark etmeden bakım bilgilerini yazdırır
    private void bakimYaz(BakimYapilabilir urun){
        System.out.println("Ütü: "+urun.utuTalimati()+" | Saklama: "+urun.saklamaOnerisi());
    }
    //her kategorinin ürün sayısını, stok değerini ve ortalama fiyatı gösteren metot
    private void kategoriOzeti(){
        if(depo.urunSayisi()==0){
            System.out.println("Kayıtlı ürün yok.");
            return;
        }
        for(Map.Entry<String,List<Urunler>> e:depo.kategoriyeGore().entrySet())System.out.println(e.getKey()+": "+e.getValue().size()+" ürün | stok değeri: "+ HesaplamaIslemleri.toplamStokDegeri(e.getValue())+" TL");
        System.out.println("Ürünlerin ortalama fiyatı:"+HesaplamaIslemleri.liraKismi(HesaplamaIslemleri.ortalamaFiyat(MagazaDeposu.getInstance().getUrunler()))+" TL");
        System.out.println("Kod sırasına göre ilk ürün: "+HesaplamaIslemleri.enKucuk(new ArrayList<>(depo.getUrunler())).getUrunKodu());
        System.out.println("Bu oturumda oluşturulan ürün nesnesi (güncellemeler dahil): "+Urunler.getUrunSayaci());
    }
    //yapılan satışları listeler
    private void satisGecmisi(){
        if(depo.getSatislar().isEmpty()) System.out.println("Henüz satış yok.");
        else{
            FormatDuzenleyici.listeYaz(depo.getSatislar());
            satisOzeti();
        }
    }
    //toplam adet ve ciroyu, son 7 günün cirosunu ve en yüksek tutarlı satışı gösterir
    private void satisOzeti(){
        int toplamAdet=0;
        double ciro=0,haftalikCiro=0;
        LocalDateTime birHaftaOnce=LocalDateTime.now().minusDays(7);
        Satis enYuksek=null;
        for(Satis s:depo.getSatislar()){
            toplamAdet+=s.getAdet();
            ciro+=s.getToplamTutar();
            if(s.getTarih().isAfter(birHaftaOnce)) haftalikCiro+=s.getToplamTutar();
            if(enYuksek==null || s.getToplamTutar()>enYuksek.getToplamTutar()) enYuksek=s;
        }
        System.out.println("Satılan toplam adet: "+toplamAdet+" | Toplam ciro: "+HesaplamaIslemleri.yuvarla(ciro)
                +" TL | Son 7 gün: "+HesaplamaIslemleri.yuvarla(haftalikCiro)+" TL");
        System.out.println("En yüksek satış: #"+enYuksek.getSatisNo()+" | "+enYuksek.getUrunKodu()+" | "
                +HesaplamaIslemleri.yuvarla(enYuksek.getToplamTutar())+" TL | "+FormatDuzenleyici.tarihSaatYaz(enYuksek.getTarih()));
    }
    //stok giriş ve çıkışlarını listeler
    private void stokHareketleri(){
        if(depo.getHareketler().isEmpty()) System.out.println("Henüz stok hareketi yok.");
        else{
            FormatDuzenleyici.listeYaz(depo.getHareketler());
            hareketOzeti(Okuyucu.metinOku("Özet için ürün kodu (tümü için Enter): "));
        }
    }
    //seçilen ürünün (ya da tüm ürünlerin) giriş-çıkış toplamını ve son hareketini gösterir
    private void hareketOzeti(String kod){
        int giren=0,cikan=0;
        StokHareketi son=null;
        for(StokHareketi h:depo.getHareketler()){
            if(!kod.isEmpty() && !h.getUrunKodu().equalsIgnoreCase(kod)) continue;
            if(h.stokArttiMi()) giren+=h.getMiktar();
            else cikan+=h.getMiktar();
            if(son==null || !h.getTarih().isBefore(son.getTarih())) son=h;
        }
        if(son==null){
            System.out.println("Bu koda ait stok hareketi yok.");
            return;
        }
        System.out.println("Toplam giriş: "+giren+" adet | Toplam çıkış: "+cikan+" adet");
        System.out.println("Son hareket: "+son.kisaBilgi()+" | "+son.islemAciklamasi()+" | stok "
                +son.getOncekiStok()+" -> "+son.getSonrakiStok()+" | "+FormatDuzenleyici.tarihSaatYaz(son.getTarih()));
    }
    //depo raporunu iki ayrı thread ile hazırlayıp ekrana yazdıran metot
    private void depoRaporu(){
        long baslangic=System.currentTimeMillis();
        RaporDefteri defter=new RaporDefteri();
        StokTarayici tarama=new StokTarayici(new ArrayList<>(depo.getUrunler()),defter);
        StokRaporGorevi gorev=new StokRaporGorevi(new ArrayList<>(depo.getUrunler()),defter);
        Thread rapor=new Thread(gorev,"DepoRaporu");
        //threadler başlatılır
        tarama.start();
        rapor.start();
        try{
            //join sayesinde iki thread de bitmeden rapor yazdırılmaz
            tarama.join();
            rapor.join();
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println("Rapor beklenirken işlem kesildi.");
            return;
        }
        for(String satir:defter.getSatirlar()) System.out.println(satir);
        Integer urunSayisi=depo.urunSayisi();
        Double deger=gorev.getToplamDeger();
        Long sure=System.currentTimeMillis()-baslangic;
        short kritikAdet=(short)tarama.getBulunanSayisi();
        char durum=kritikAdet>0?'!':'-';
        float kritikOran=urunSayisi==0?0f:kritikAdet*100f/urunSayisi;
        int toplamAdet=0;
        for(Urunler urun:depo.getUrunler()) toplamAdet+=urun.getUrunStok();
        System.out.printf("Toplam ürün: %d | Depo değeri: %.2f TL | Kritik: %d (%%%.1f) | Durum: %c | Rapor süresi: %d ms%n"
                ,urunSayisi,deger,kritikAdet,kritikOran,durum,sure);
        System.out.printf("Toplam koli sayısı: %d | Koliye girmeyen adet: %d%n", HesaplamaIslemleri.koliSayisi(toplamAdet),HesaplamaIslemleri.kalanAdet(toplamAdet));
    }
    //ürünün ad ve özelliklerini günceller, boş bırakılan alan aynı kalır
    //yeni nesne oluşturulduğu için geçersiz bir değer girilirse eski kayıt bozulmaz
    private void urunBilgisiGuncelle()throws HataliUrunException{
        Urunler eski=depo.urunBul(Okuyucu.metinOku("Ürün kodu: "));
        if(eski==null) throw new HataliUrunException("Ürün bulunamadı.");
        String kod=eski.getUrunKodu();
        double fiyat=eski.getUrunFiyati();
        int stok=eski.getUrunStok();
        String girilenAd=yeniDeger("Ürün adı",eski.getUrunAdi());
        String ad=girilenAd.equals(eski.getUrunAdi())?girilenAd:FormatDuzenleyici.adDuzenle(girilenAd);
        Urunler yeni;
        if(eski instanceof Tisort){
            Tisort t=(Tisort)eski;
            yeni=new Tisort(kod,ad,fiyat,stok,yeniDeger("Beden",t.getBeden()),yeniDeger("Sezon",t.getSezon()),
                    yeniDeger("Kumaş",t.getKumas()),yeniDeger("Kol tipi",t.getKolTipi()));
        }
        else if(eski instanceof Gomlek){
            Gomlek g=(Gomlek)eski;
            yeni=new Gomlek(kod,ad,fiyat,stok,yeniDeger("Beden",g.getBeden()),yeniDeger("Sezon",g.getSezon()),
                    yeniDeger("Kumaş",g.getKumas()),yeniDeger("Yaka tipi",g.getYakaTipi()));
        }
        else{
            AltGiyim a=(AltGiyim)eski;
            String beden=yeniDeger("Beden",a.getBeden());
            String kumas=yeniDeger("Kumaş",a.getKumas());
            yeni=eski instanceof Etek?new Etek(kod,ad,fiyat,stok,beden,kumas):new Pantolon(kod,ad,fiyat,stok,beden,kumas);
        }
        depo.urunGuncelle(yeni);
        System.out.println("Ürün güncellendi: "+yeni);
    }
    //mevcut değeri gösterir, Enter'a basılırsa aynı değeri döndürür
    private String yeniDeger(String alan,String mevcut){
        String giris=Okuyucu.metinOku(alan+" ["+mevcut+"]: ");
        return giris.isEmpty()?mevcut:giris;
    }
    //mevcut şifre doğruysa yeni şifreyi kaydeder
    private void parolaDegistir(){
        String eski=Okuyucu.metinOku("Mevcut şifre: ");
        String yeni=Okuyucu.metinOku("Yeni şifre (en az 4 karakter): ");
        System.out.println(UygulamaAyarlari.getInstance().parolaDegistir(eski,yeni)?"Şifre güncellendi.":"Şifre değiştirilemedi.");
    }
}
