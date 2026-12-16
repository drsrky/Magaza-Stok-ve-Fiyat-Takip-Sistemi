package Urunler;

public class Urunler {
    private String urunKodu;
    private String urunAdi;
    private double urunFiyati;
    private int urunStok;

    public String getUrunKodu() {
        return urunKodu;
    }

    public void setUrunKodu(String urunKodu) {
        this.urunKodu = urunKodu;
    }

    public String getUrunAdi() {
        return urunAdi;
    }

    public void setUrunAdi(String urunAdi) {
        this.urunAdi = urunAdi;
    }

    public double getUrunFiyati() {
        return urunFiyati;
    }

    public void setUrunFiyati(double urunFiyati) {
        this.urunFiyati = urunFiyati;
    }

    public int getUrunStok() {
        return urunStok;
    }

    public void setUrunStok(int urunStok) {
        this.urunStok = urunStok;
    }
    public Urunler(String urunKodu,String urunAdi, double urunFiyati, int urunStok){
        System.out.println("Ürünler sayfasına hoşgeldiniz.");
        this.urunAdi=urunAdi;
        this.urunFiyati=urunFiyati;
        this.urunAdi=urunAdi;
        this.urunKodu=urunKodu;
    }
    public Urunler(){

    }
}
