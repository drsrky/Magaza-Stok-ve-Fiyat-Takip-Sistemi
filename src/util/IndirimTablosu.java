package util;

//sadece util paketi içinde kullanıldığı için public yapılmadı
class IndirimTablosu {
    private static final int[][] TABLO = new int[3][2];
    static {
        TABLO[0][0] = 100;
        TABLO[0][1] = 5;
        TABLO[1][0] = 500;
        TABLO[1][1] = 10;
        TABLO[2][0] = 1000;
        TABLO[2][1] = 15;
    }
    //fiyata uyan indirim oranını bulur
    static int oranBul(double fiyat) {
        int oran = 0;
        for (int i = 0; i < TABLO.length; i++) {
            if (fiyat >= TABLO[i][0]) {
                oran = TABLO[i][1];
            }
        }
        return oran;
    }
    //tabloyu yazıya çevirir
    static String tabloMetni() {
        StringBuilder sb = new StringBuilder();
        System.out.println("Önerilen indirim oranları:");
        for (int[] satir : TABLO) {
            sb.append(satir[0]).append(" TL ve üzeri için: %").append(satir[1]).append(" | ");
        }
        return sb.toString();
    }
}
