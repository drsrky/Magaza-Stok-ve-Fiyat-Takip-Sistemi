package exception;
//unchecked
//geçersiz bir değer girildiğinde fırlatılır
public class GecersizDegerException extends RuntimeException {
    //hata mesajını üst sınıfa iletir
    public GecersizDegerException(String mesaj) {
        super(mesaj);
    }
}
