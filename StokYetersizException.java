package exception;
//(checked)
public class StokYetersizException extends Exception {
    private final int mevcutStok;
    private final int istenenAdet;
    public StokYetersizException(String urunKodu, int mevcutStok, int istenenAdet) {
        super(urunKodu + " için stok yetersiz. Mevcut: " + mevcutStok + ", istenen: " + istenenAdet);
        this.mevcutStok = mevcutStok;
        this.istenenAdet = istenenAdet;
    }
    public int getMevcutStok() {
        return mevcutStok;
    }
    public int getIstenenAdet() {
        return istenenAdet;
    }
}
