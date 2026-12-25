package app;
import menu.Giris;
import service.MagazaDeposu;
//programın başladığı ana sınıf
public class Main {
    //program buradan çalışmaya başlar
    public static void main(String[] args) {
        //singleton yapısı sayesinde MagazaDeposu sınıfından yalnızca bir nesne alınıyor
        //daha sonra baslangicYukle metodumuz ile daha önce girmiş olduğumuz bilgiler aktarılıyor
        //sonrasında Giris sınıfının başlat metodunu kullanarak programımızı başlatıyoruz.
    MagazaDeposu.getInstance().baslangicYukle();
    new Giris().baslat();
    }
}
