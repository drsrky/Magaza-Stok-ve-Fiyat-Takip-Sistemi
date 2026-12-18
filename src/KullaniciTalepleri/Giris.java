package KullaniciTalepleri;
import Dosya.DosyaIslemleri;
import Urunler.Urunler;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public abstract class Giris {

    public static void karsilamaEkrani() throws HataliUrunException {
        int secim=0;
        System.out.println("Mağaza Stok ve Fiyat Takip Sistemi'ne Hoşgeldiniz!");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Yapmak istediğiniz işlemi tuşlayınız."
                    + "\n1-Ürün Listesi Görüntüleme"
                    + "\n2-Yeni Ürün Ekleme"
                    + "\n3-Fiyat Güncelleme"+
                     "\n4-Stok Güncelleme"
                    + "\n5-İndirim Tarihlerini Görüntüleme");
            try {
                int sayi = scanner.nextInt();
                if (sayi >= 1 && sayi <= 5) {
                    secim = sayi;
                    scanner.nextLine();
                    break;
                } else {
                    System.out.println("Lütfen 1-5 arasında bir sayı giriniz.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Lütfen yalnızca sayı giriniz.");
                scanner.nextLine();
            }
        }
        switch (secim){
            case 1: {
                System.out.println("Ürün Kodu/Adı/Fiyatı/Stoğu");
                DosyaIslemleri.dosyaOkuma();
                System.out.println("Giriş ekranına dönmek için 0 tuşlayınız.");
                String donus = scanner.nextLine();
                if (donus.equals("0")) {
                    karsilamaEkrani();
                    return;
                }          }break;
            case 2:{
                boolean kontrol = false;
                while(!kontrol) {
                    try {
                        System.out.println("Eklemek istediğiniz ürünü : Ürün Kodu, Ürün İsmi," +
                                "Ürün Fiyatı, Stok formatında giriniz.\n Giriş ekranına dönmek için 0 tuşlayınız.");
                        String urunBilgisiKontrol = scanner.nextLine();
                        if (urunBilgisiKontrol.equals("0")) {
                            karsilamaEkrani();
                            return;
                        }
                        BilgiKontrol urun = new BilgiKontrol();
                        urun.yeniUrunKontrolEt(urunBilgisiKontrol);
                        DosyaIslemleri.dosyaYazma(urunBilgisiKontrol);
                        kontrol = true;
                    }
                    catch (HataliUrunException e) {
                        System.out.println(e.getMessage());
                        System.out.println("Lütfen ürün bilgilerini tekrar giriniz.\n");
                    }
                    catch (NumberFormatException e) {
                        System.out.println("Lütfen ürün kodu, ürün fiyatı ve stoğunu sayı olarak giriniz!");
                    }
                }
            }break;
            case 3:{
                System.out.println("Ürün Kodu/Adı/Fiyatı/Stoğu");
                DosyaIslemleri.dosyaOkuma();
                System.out.print("Fiyatını güncellemek istediğiniz ürünün kodunu giriniz:");
            }break;
            case 4:{
                System.out.println("Ürün Kodu/Adı/Fiyatı/Stoğu");
                DosyaIslemleri.dosyaOkuma();
                System.out.print("Stoğunu güncellemek istediğiniz ürünün kodunu giriniz:");
            }break;
            case 5:{

            }break;
        }
    }
}