package model;
import java.time.LocalDateTime;

public class StokCikisi extends StokHareketi {
 public StokCikisi(String kod,int miktar,int onceki,int sonraki){
  super(kod,miktar,onceki,sonraki);
 }
 public StokCikisi(String kod,int miktar,int onceki,int sonraki,LocalDateTime tarih){
  super(kod,miktar,onceki,sonraki,tarih);
 }
 @Override
 public String islemTuru(){
  return "CIKIS";
 }
 @Override
 public String islemAciklamasi(){
  return "Depodan ürün çıkışı";
 }
}
