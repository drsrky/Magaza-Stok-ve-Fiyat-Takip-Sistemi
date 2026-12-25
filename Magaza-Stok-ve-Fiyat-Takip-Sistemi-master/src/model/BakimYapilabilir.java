package model;
//giyim ürünlerinin bakımıyla ilgili bilgileri veren interface
public interface BakimYapilabilir {
    //ürünün nasıl yıkanacağını söyler
    String yikamaTalimati();
    //ürünün nasıl ütüleneceğini söyler
    String utuTalimati();
    //ürünün nasıl saklanacağını söyler
    String saklamaOnerisi();
}
