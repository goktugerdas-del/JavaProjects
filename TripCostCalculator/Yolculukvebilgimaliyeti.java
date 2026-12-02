
import java.util.Scanner;

public class Yolculukvebilgimaliyeti {

    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ad Soyad giriniz-->");
        String adSoyad = scanner.nextLine();
        
        System.out.print("Öğrenci No giriniz-->");
        long ogrNo = scanner.nextLong();
        
        System.out.print("Gidilen mesafeyi giriniz (KM)-->>");
        int mesafe = scanner.nextInt();
        
        System.out.print("Kullanılan yakıt miktarını giriniz (L)-->");
        int yakit = scanner.nextInt();
        
        System.out.print("Yakıtın Litre fiyatını giriniz (TL)-->");
        double fiyat = scanner.nextDouble();
        
        System.out.print("Yolculuk süresini giriniz (dakika)-->");
        int süre = scanner.nextInt();
   
    
        double yakitMaliyeti = yakit * fiyat;
        double ortTüketim = ((double)yakit/mesafe)*100;
        double kmYakitMaliyet = (yakit * fiyat) / (double)mesafe;
        int saat = süre/60 ;
        int dakika = süre % 60;
        int kontrolKod = (int)(ogrNo % 100);
        
       
        System.out.println("\n\n\n\n\n");
        System.out.println("------------Yolculuk Bilgi ve Maliyet Hesaplayıcı------------\n");
        System.out.println("Öğrencinin adı soyadı-->"+adSoyad);
        System.out.println("Öğrencinin numarası-->"+ogrNo);
        System.out.println("Yolculuk mesafesi-->"+mesafe);
        System.out.println("Kullanılan toplam yakıt miktarı-->"+yakit);
        System.out.println("Toplam yakıt maliyeti-->"+yakitMaliyeti);
        System.out.printf("100 km'de ortalama yakıt tüketimi-->%.2f\n",ortTüketim);
        System.out.printf("Kilometre başına yakıt maliyeti-->%.2f\n",kmYakitMaliyet);
        System.out.println("Bu yolculuk "+saat+" saat "+dakika+" dakika sürmüştür.");
        System.out.println("\n\nÖğrenci Kontrol Kodu :"+kontrolKod); 
    
    }

}

 
