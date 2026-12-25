package service;

import exception.HataliUrunException;
import exception.StokYetersizException;
import model.*;
import util.DosyaIslemleri;
import util.HesaplamaIslemleri;
import java.util.*;

//ürün, satış ve stok hareketlerini tutan merkezi depo sınıfı
public final class MagazaDeposu {
    private static MagazaDeposu instance;
    private final Depo<Urunler> depo = new Depo<>();
    private final Set<Urunler> kodKumesi = new HashSet<>();
    private final Map<String, Double> fiyatlar = new HashMap<>();
    private final LinkedList<Satis> satislar = new LinkedList<>();
    private final List<StokHareketi> hareketler = new ArrayList<>();
    //dışarıdan nesne oluşturulamasın diye private
    private MagazaDeposu() {}
    //tek nesneyi döndürür, yoksa önce oluşturur
    public static synchronized MagazaDeposu getInstance() {
        if(instance==null) instance=new MagazaDeposu();
        return instance;
    }
    //MagazaDeposu'nu Singleton yaparak sınıftan yalnızca bir nesne oluşturulmasını ve
    //programın her yerinde aynı nesnenin kullanılmasını sağladık.
    public void baslangicYukle() {
        for(Urunler urun:DosyaIslemleri.urunleriOku())
            if(kodKumesi.add(urun)) depo.ekle(urun);
            else {
                System.out.println(urun.getUrunKodu()+" dosyada iki kez var, ikincisi atlandı.");
                DosyaIslemleri.urunDosyasiniYedekle();
            }
        satislar.addAll(DosyaIslemleri.satislariOku());
        Collections.reverse(satislar);
        hareketler.addAll(DosyaIslemleri.hareketleriOku());
    }
    //üstteki metot yardımıyla program başlatıldığında dosyalardaki bilgiler belleğe aktarılır.
    public synchronized void urunEkle(Urunler u) throws HataliUrunException {
        if(!kodKumesi.add(u)) throw new HataliUrunException(u.getUrunKodu()+" zaten kayıtlı.");
        //HashSet'e aynı kodu tekrar ekleyemeyeceğimiz için ürünün çoktan kayıtlı olup
        //olmadığını kontrol edebiliyoruz. Kayıtlı değilse depomuza ekliyoruz.
        depo.ekle(u);
        kaydet();
    }
    //synchronized sayesinde ürün ekleme ve silme işlemleri sıralı ve güvenli yapılır.
    public synchronized void urunSil(String kod) throws HataliUrunException {
        Urunler urun=urunBul(kod);
        if(urun==null)throw new HataliUrunException("'"+kod+"'lu ürün bulunamadı.");
        depo.sil(urun);
        kodKumesi.remove(urun);
        fiyatlar.remove(urun.getUrunKodu());
        kaydet();
    }
    //aynı koda sahip ürünü yeni bilgilerle değiştirir, kampanya bilgisi korunur
    public synchronized void urunGuncelle(Urunler yeni) throws HataliUrunException {
        int indeks=depo.indeksBul(yeni.getUrunKodu());
        if(indeks<0) throw new HataliUrunException("'"+yeni.getUrunKodu()+"'lu ürün bulunamadı.");
        Urunler eski=depo.getListe().get(indeks);
        yeni.setIndirimOrani(eski.getIndirimOrani());
        yeni.setKampanyaBaslangic(eski.getKampanyaBaslangic());
        yeni.setKampanyaBitis(eski.getKampanyaBitis());
        depo.guncelle(indeks,yeni);
        kodKumesi.remove(eski);
        kodKumesi.add(yeni);
        kaydet();
    }
    //ilgili ürün kodu depo içinde aranıyor
    public Urunler urunBul(String kod){
        return depo.kodlaBul(kod.trim().toUpperCase());
    }
    //ürünün fiyatını değiştirir, eski fiyatı map içinde saklar
    public synchronized void fiyatGuncelle(String kod,double fiyat) throws HataliUrunException{
        Urunler urun=urunBul(kod);
        if(urun==null)throw new HataliUrunException("'"+kod+"'lu ürün bulunamadı.");
        double onceki=urun.getUrunFiyati();
        urun.setUrunFiyati(fiyat);
        if(fiyatlar.containsKey(urun.getUrunKodu())) fiyatlar.replace(urun.getUrunKodu(),onceki);
        else fiyatlar.put(urun.getUrunKodu(),onceki);
        kaydet();
    }
    //güncellemeden önceki fiyatı verir
    public Double eskiFiyat(String kod) {
        return fiyatlar.get(kod.trim().toUpperCase());
    }
    //stok girişi veya çıkışı yapar ve hareketi kaydeder
    public synchronized void stokHareketi(String kod,int miktar,boolean giris) throws HataliUrunException,StokYetersizException{
        Urunler urun=urunBul(kod);
        if(urun==null)throw new HataliUrunException("'"+kod+"'lu ürün bulunamadı.");
        int eskiStok=urun.getUrunStok();
        if(giris) urun.stokArtir(miktar);
        else urun.stokAzalt(miktar);
        int yeniStok=urun.getUrunStok();
        hareketler.add(giris?new StokGirisi(urun.getUrunKodu(),miktar,eskiStok,yeniStok):new StokCikisi(urun.getUrunKodu(),miktar,eskiStok,yeniStok));
        kaydet();
        DosyaIslemleri.hareketleriYaz(hareketler);
    }
    /*
    Kullanıcının yaptığı girişe göre önce sistemde ürünün olup olmadığını kontrol eder.
    Daha sonra işlem ve değiştirilecek stok miktarı alınır. Bunlara göre işlemler yapılır
    ve değişiklikler kaydedilir.
     */
    public synchronized Satis satisYap(String kod,int adet)throws HataliUrunException,StokYetersizException{
        Urunler urun=urunBul(kod);
        if(urun==null)throw new HataliUrunException("'"+kod+"'lu ürün bulunamadı.");
        int eskiStok=urun.getUrunStok();
        urun.stokAzalt(adet);
        double tutar= HesaplamaIslemleri.yuvarla(urun.indirimliFiyat()*adet);
        Satis satis=new Satis(urun.getUrunKodu(),adet,tutar);
        satislar.addFirst(satis);
        hareketler.add(new StokCikisi(urun.getUrunKodu(),adet,eskiStok,urun.getUrunStok()));
        DosyaIslemleri.satisYaz(satis);kaydet();
        DosyaIslemleri.hareketleriYaz(hareketler);
        return satis;
    }
    /*
    stok azaltma işlemi gibi ilerler ancak satılan ürünlerin toplam kazancını yuvarla metodu ile söyler
    daha sonra satışlara ve hareketlere kaydedilir.
     */
    //ürünleri verilen ölçüte göre sıralanmış yeni bir liste olarak döndürür
    public List<Urunler> siraliListe(Comparator<Urunler> c){
        List<Urunler> liste=new ArrayList<>(depo.getListe());
        if(c==null)Collections.sort(liste);
        else liste.sort(c);
        return liste;
    }
    //depo listemizin kopyasını oluşturup kullanıcının girdiği seçime göre
    //karşılaştırma yapıp listeliyor. sonra bu listeyi döndürüyor
    //ürünleri kategorilerine göre gruplar
    public Map<String,List<Urunler>> kategoriyeGore(){
        Map<String,List<Urunler>> m=new TreeMap<>();
        for(Urunler u:depo.getListe())
            m.computeIfAbsent(u.kategori(),k->new ArrayList<>()).add(u);
        return m;
    }
    /*
    ürünleri kategorilerine göre gruplandırmak için map oluşturuyoruz
    treemap kullanarak da alfabetik sırada tutuyoruz
    computeIfAbsent ile kategori yoksa listesini oluşturuyoruz
    varsa listeye ekleyip gruplandırılmış halini döndürüyoruz
     */
    //ürün listesini değiştirilemez olarak verir
    public List<Urunler> getUrunler(){
        return depo.getListe();
    }
    //depodaki ürün sayısını verir
    public int urunSayisi(){
       return depo.boyut();
    }
        //satışları değiştirilemez liste olarak verir
        public List<Satis> getSatislar(){
        return Collections.unmodifiableList(satislar);
    }
    //stok hareketlerini değiştirilemez liste olarak verir
    public List<StokHareketi> getHareketler(){
        return Collections.unmodifiableList(hareketler);
    }
    //ürünleri dosyaya yazar
    public void kaydet(){
        DosyaIslemleri.urunleriYaz(depo.getListe());
    }
}
