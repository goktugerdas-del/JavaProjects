import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Lütfen analiz edilecek metni giriniz: ");
            String metin = scanner.nextLine();

            int secim;

            do {
                System.out.println("\nMenü");
                System.out.println("1 - Metin Bilgilerini Göster");
                System.out.println("2 - İlk ve Son Karakteri Göster");
                System.out.println("3 - Sesli Harf Sayısını Hesapla");
                System.out.println("4 - Rakam ve Boşluk Sayısını Hesapla");
                System.out.println("5 - Metin İçerisinde Kelime Ara");
                System.out.println("6 - Metni Tersten Yazdır");
                System.out.println("0 - Programdan Çık");
                System.out.print("Seçiminiz: ");

                secim = scanner.nextInt();
                scanner.nextLine();
                int uzunluk = metin.length();
                switch (secim){
                    case 1 :
                        System.out.println("Metin bilgileri su sekildedir:\nUzunluk:"+uzunluk+"\n"+metin.toLowerCase()+"\n"+metin.toUpperCase());
                        break;
                    case 2:
                        System.out.println("Metnin ilk karakteri:"+metin.charAt(0));
                        System.out.println("Metnin son karakteri:"+metin.charAt(uzunluk-1));
                        break;
                    case 3 :
                        int sesliSayisi=0;
                        String kucukMetin = metin.toLowerCase();
                        for(int i=0;i<kucukMetin.length();i++){
                            char sesliHarf =kucukMetin.charAt(i);
                            if (sesliHarf == 'a' || sesliHarf == 'e' || sesliHarf == 'i' || sesliHarf == 'o' || sesliHarf == 'u'){
                                sesliSayisi++;
                            }
                        }
                        System.out.println("Sesli Harf Sayısı: " + sesliSayisi);
                        break;
                    case 4 :
                        int rakamSayisi=0;
                        int boslukSayisi=0;
                        for (int i = 0; i < metin.length(); i++) {
                        char index = metin.charAt(i);
                        if(index >= '0' && index <= '9'){
                            rakamSayisi++;
                        }
                        if (index==' '){
                            boslukSayisi++;
                        }
                        }
                        System.out.println("Girilen metinde bulunan bosluk miktari:"+boslukSayisi);
                        System.out.println("Girilen metinde bulunan rakam miktari:"+rakamSayisi);
                        break;
                    case 5 :
                        System.out.print("Metin içinde aranacak kelimeyi giriniz: ");
                        String kelime = scanner.nextLine();
                        if (metin.contains(kelime)) {
                            int indeks = metin.indexOf(kelime);
                            System.out.println("Kelime metin içerisinde bulundu.");
                            System.out.println("Başladığı ilk indeks: " + indeks);
                        } else {
                            System.out.println("Kelime metin içerisinde bulunamadı.");
                        }
                        break;
                    case 6 :
                        for(int i= uzunluk-1 ; i!=-1 ; i-- ){
                            System.out.print(metin.charAt(i));
                        }
                        System.out.println();
                        break;
                    default:
                        if(secim!=0) {
                            System.out.println("Gecersiz secenek sectiniz lutfen tekrar seciniz.");
                        }
                        break;
                }
            }while (secim != 0);
        }
}
