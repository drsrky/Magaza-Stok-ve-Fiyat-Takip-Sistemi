package model;

//fiyatı hesaplanabilen ürünler için interface
public interface FiyatHesaplanabilir {
    //indirimsiz fiyat
    double normalFiyat();
    //güncel fiyat
    double indirimliFiyat();
    //kampanya var mı
    boolean kampanyadaMi();
}
