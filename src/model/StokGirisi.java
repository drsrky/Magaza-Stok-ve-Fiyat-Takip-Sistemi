package model;
import java.time.LocalDateTime;

public class StokGirisi extends StokHareketi {
 public StokGirisi(String kod,int miktar,int onceki,int sonraki){
  super(kod,miktar,onceki,sonraki);
 }
 public StokGirisi(String kod,int miktar,int onceki,int sonraki,LocalDateTime tarih){
  super(kod,miktar,onceki,sonraki,tarih);
 }
 @Override
 public String islemTuru(){
  return "GIRIS";
 }
 @Override
 public String islemAciklamasi(){
  return "Depoya ürün girişi";
 }
}
