BMT-209 Nesne Yönelimli Programlama - Dönem Projesi
Mağaza Stok ve Fiyat Takip Sistemi

Hazırlayanlar: Hatice Sıla Gündeşli-25181616049 & Duru Yüksel Sarıkaya-25181616001

1. PROJE NE YAPIYOR?
Bir giyim mağazasının stok, fiyat, kampanya ve satışlarını takip etmek için yaptığımız
bir konsol programı. Kasa sistemi ve çalışan rolleri eklemedik.

2. JAVA SÜRÜMÜ
Java 17 veya üstü gerekiyor. Ek bir kütüphane kullanmadık.

 3. NASIL ÇALIŞTIRILIR?

 IntelliJ IDEA ile çalıştırma

1. Proje bilgisayara indirilir.
2. IntelliJ IDEA üzerinden proje klasörü açılır.
3. Projeye uygun JDK sürümü seçilir.
4. `src/app/Main.java` dosyası açılır.
5. `main` metodunun yanındaki Run butonuna basılır.

Terminal üzerinden çalıştırma

Projenin ana klasöründe terminal açılarak aşağıdaki komutlar sırasıyla çalıştırılır.

```bash
javac -encoding UTF-8 -d out -sourcepath src src/app/Main.java
```

```bash
java -cp out app.Main
```

Bilgisayarda JDK kurulu olmalıdır. Türkçe karakter sorunları yaşanması durumunda proje IntelliJ IDEA üzerinden çalıştırılabilir.

4. GİRİŞ
İlk şifre 1234. 3 kere deneme hakkınız var.
Şifre veri/ayarlar.txt dosyasında düz yazı olarak duruyor, 14. menüden değiştirebilirsiniz.
Basit bir giriş kontrolü olduğu için çok güvenli değil.

5. MENÜ
  1  Ürünleri listele (koda, ada, fiyata veya stoğa göre sıralı)
  2  Yeni ürün ekle (tişört için hızlı ekleme de var)
  3  Ürün sil
  4  Fiyat güncelle
  5  Stok girişi / çıkışı
  6  Kampanya tanımla
  7  İndirim tarihlerini göster
  8  Satış yap
  9  Ürün ara / detaylarını gör
  10 Kategoriye göre rapor
  11 Satış geçmişi ve ciro özeti
  12 Stok hareketleri ve ürün bazlı özet
  13 Genel envanter raporu (iki ayrı thread ile)
  14 Şifre değiştir
  15 Ürün bilgilerini güncelle (boş bıraktığınız alan değişmez)
  0  Kaydet ve çık

Girerken dikkat edilecekler:
  - Ürün kodu 3-8 karakter olmalı ve harfle başlamalı (örnek: T001)
  - Bedenler: XS, S, M, L, XL, XXL
  - Stok 0 ile 1000 arasında olmalı
  - Fiyat 0'dan büyük olmalı, en fazla 10000 TL olabilir

6. VERİ DOSYALARI (veri/ klasörü)
  urunler.txt            ürünler ve kampanya bilgileri
  satislar.txt           satış kayıtları
  stok_hareketleri.txt   stok giriş / çıkış geçmişi
  ayarlar.txt            giriş şifresi
  urunler_yedek.txt      ürün dosyasında hatalı satır varsa oluşan yedek
Program veri klasörünü proje_duzenleme içinde veya bir üst klasörde arıyor.

7. PAKETLER
  app        Main sınıfı (program buradan başlıyor)
  menu       Giris (şifre kontrolü ve menü)
  model      ürün, satış, stok hareketi sınıfları, interface'ler ve Depo<T>
  ayarlar   MagazaDeposu, UygulamaAyarlari ve thread sınıfları
  util       dosya, biçimlendirme, hesaplama, sıralama ve klavyeden okuma
  exception  kendi yazdığımız exception sınıfları

8. KULLANDIĞIMIZ OOP YAPILARI
- Abstract sınıflar: Urunler, UstGiyim, AltGiyim, StokHareketi
- Kalıtım:
    Urunler -> UstGiyim -> Tisort, Gomlek
    Urunler -> AltGiyim -> Pantolon, Etek
    StokHareketi -> StokGirisi, StokCikisi
- Interface'ler: FiyatHesaplanabilir, StokTakipEdilebilir, BakimYapilabilir
- Exception'lar: HataliUrunException ve StokYetersizException (checked),
  GecersizDegerException (unchecked)
- Singleton: MagazaDeposu ve UygulamaAyarlari. Singleton yapısı bozulmasın diye
  bu sınıfları final yaptık.
- Thread'ler: StokTarayici (Thread'den kalıtım alıyor), StokRaporGorevi (Runnable)
- synchronized: İki rapor thread'i aynı RaporDefteri listesine yazıyor. synchronized
  kullanmasaydık race condition olabilirdi, yani satır kaybolabilir veya liste
  bozulabilirdi. Stok girişi / çıkışı ve satış metotlarını da synchronized yaptık.