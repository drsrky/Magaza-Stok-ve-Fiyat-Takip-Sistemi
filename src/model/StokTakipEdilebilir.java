package model;

import exception.StokYetersizException;

public interface StokTakipEdilebilir {
    void stokArtir(int adet);
    void stokAzalt(int adet) throws StokYetersizException;
    boolean kritikMi();
}
