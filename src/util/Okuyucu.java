package util;

import java.util.InputMismatchException;
import java.util.Scanner;

//klavyeden güvenli okuma yapan sınıf
public class Okuyucu {
    private static final Scanner SCANNER = new Scanner(System.in);
    //nesne oluşturulmasın diye private
    private Okuyucu() {
    }
    //Oku metotlarıyla istenen biçimde ifade girilip girilmediği kontrol edilir
    //girilmediyse uygun hata mesajları verilir
    //tam sayı okur
    public static int tamSayiOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                int sayi = SCANNER.nextInt();
                SCANNER.nextLine();
                return sayi;
            }
            catch (InputMismatchException e) {
                SCANNER.nextLine();
                System.out.println("Lütfen yalnızca tam sayı giriniz.");
            }
        }
    }
    //belirtilen aralıkta sayı okur
    public static int sinirliSayiOku(String mesaj, int min, int maks) {
        while (true) {
            int sayi = tamSayiOku(mesaj);
            if (sayi < min || sayi > maks) {
                System.out.println("Lütfen " + min + " ile " + maks + " arasında bir sayı giriniz.");
                continue;
            }
            return sayi;
        }
    }
    //ondalıklı sayı okur
    public static double ondalikOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                String giris = SCANNER.nextLine().trim().replace(',', '.');
                double sayi = Double.parseDouble(giris);
                if (Double.isNaN(sayi) || Double.isInfinite(sayi)) throw new NumberFormatException();
                return sayi;
            }
            catch (NumberFormatException e) {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
            }
        }
    }
    //metin okur
    public static String metinOku(String mesaj) {
        System.out.print(mesaj);
        return SCANNER.nextLine().trim();
    }
    //evet hayır sorusu sorar
    public static boolean evetMi(String mesaj) {
        String cevap = metinOku(mesaj + " (e/h): ");
        return cevap.equalsIgnoreCase("e") || cevap.equalsIgnoreCase("evet");
    }
}
