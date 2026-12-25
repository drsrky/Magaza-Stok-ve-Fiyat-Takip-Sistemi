package model;
import java.time.LocalDateTime;

//depoya ürün girişini temsil eder
public class StokGirisi extends StokHareketi {
 //yeni kayıt için
 public StokGirisi(String kod,int miktar,int onceki,int sonraki) {
  super(kod,miktar,onceki,sonraki);
 }
 //dosyadan okunan kayıt için
 public StokGirisi(String kod,int miktar,int onceki,int sonraki,LocalDateTime tarih){
  super(kod,miktar,onceki,sonraki,tarih);
 }
 //işlem türünü döndürür
 @Override
 public String islemTuru(){
  return "GIRIS";
 }
 //işlem açıklamasını döndürür
 @Override
 public String islemAciklamasi(){
  return "Depoya ürün girişi";
 }
}
