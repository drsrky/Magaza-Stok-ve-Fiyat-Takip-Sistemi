package model;

import exception.StokYetersizException;

//stoğu takip edilen ürünler için interface
public interface StokTakipEdilebilir {
    //stok ekler
    void stokArtir(int adet);
    //stok düşer
    void stokAzalt(int adet) throws StokYetersizException;
    //kritik seviye kontrolü
    boolean kritikMi();
}
