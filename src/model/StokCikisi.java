package model;
import java.time.LocalDateTime;

//depodan ürün çıkışını temsil eder
public class StokCikisi extends StokHareketi {
 //yeni kayıt için
 public StokCikisi(String kod,int miktar,int onceki,int sonraki){
  super(kod,miktar,onceki,sonraki);
 }
 //dosyadan okunan kayıt için
 public StokCikisi(String kod,int miktar,int onceki,int sonraki,LocalDateTime tarih){
  super(kod,miktar,onceki,sonraki,tarih);
 }
 //işlem türünü döndürür
 @Override
 public String islemTuru(){
  return "CIKIS";
 }
 //işlem açıklamasını döndürür
 @Override
 public String islemAciklamasi(){
  return "Depodan ürün çıkışı";
 }
}
