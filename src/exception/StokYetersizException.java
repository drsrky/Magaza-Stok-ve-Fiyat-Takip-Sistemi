package exception;
/*(checked)*/
//stoktan fazla ürün istendiğinde fırlatılır
public class StokYetersizException extends Exception {
    private final int mevcutStok;
    private final int istenenAdet;
    //kod, mevcut stok ve istenen adetten mesaj oluşturur
    public StokYetersizException(String urunKodu, int mevcutStok, int istenenAdet) {
        super(urunKodu + " için stok yetersiz. Mevcut: " + mevcutStok + ", istenen: " + istenenAdet);
        this.mevcutStok = mevcutStok;
        this.istenenAdet = istenenAdet;
    }
    //hata anındaki stok
    public int getMevcutStok() {
        return mevcutStok;
    }
    //istenen adet
    public int getIstenenAdet() {
        return istenenAdet;
    }
}
