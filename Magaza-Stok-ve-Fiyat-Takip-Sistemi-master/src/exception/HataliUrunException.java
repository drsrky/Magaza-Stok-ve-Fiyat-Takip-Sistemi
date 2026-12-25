package exception;
/*(checked) */
//ürünle ilgili hatalarda fırlatılır
public class HataliUrunException extends Exception {
    //hata mesajını üst sınıfa iletir
    public HataliUrunException(String mesaj) {
        super(mesaj);
    }
}
