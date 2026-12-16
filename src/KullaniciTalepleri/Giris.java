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

            }
            case 2:{
                boolean kontrol = false;
                while(!kontrol) {
                    try {
                        System.out.println("Eklemek istediğiniz ürünü \n Ürün Kodu, Ürün İsmi," +
                                "Ürün Fiyatı, Stok \n formatında giriniz.");
                        Scanner urunBilgisi = new Scanner(System.in);
                        String urunBilgisiKontrol = urunBilgisi.nextLine();
                        BilgiKontrol urun = new BilgiKontrol();
                        urun.yeniUrunKontrolEt(urunBilgisiKontrol);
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

            }
            case 3:{

            }
            case 4:{

            }
            case 5:{

            }
        }
    }
}