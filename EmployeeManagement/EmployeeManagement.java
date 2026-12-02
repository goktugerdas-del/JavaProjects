import java.util.ArrayList;
import java.util.Scanner;
 class EmployeeManagement {
     static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        boolean menu=true;
        while (menu){
        System.out.print("\nPROGRAM MENÜSÜ\n" +
                "\n" +
                "------------- ÇALIŞAN TAKİP SİSTEMİ -------------\n" +
                "\n" +
                "1 - Tam Zamanlı Çalışan Ekle\n" +
                "2 - Yarı Zamanlı Çalışan Ekle\n" +
                "3 - Tüm Çalışanları Listele\n" +
                "4 - Çalışan Ara\n" +
                "5 - En Yüksek Maaşa Sahip Çalışanı Göster\n" +
                "6 - Başarılı Çalışanları Listele\n" +
                "7 - Toplam Çalışan Sayısını Göster\n" +
                "0 - Programdan Çık\n" +
                "\n" +
                "Seçiminiz:");
        int secim = scanner.nextInt();
        switch (secim){
            case 1: {
                System.out.print("\nÇalışan numarası Giriniz :");
                long calisanNo = scanner.nextLong();
                scanner.nextLine();
                System.out.print("Çalışan Ad Soyad Giriniz:");
                String calisanAdSoyad = scanner.nextLine();
                int[] puanlar=PerfPuanKontrol();
                System.out.print("Temel Maaş Giriniz :");
                double temelMaas = scanner.nextDouble();
                System.out.print("Bonus Giriniz :");
                double bonus = scanner.nextDouble();
                Employee FTemp = new FullTimeEmployee(calisanNo, calisanAdSoyad, puanlar, temelMaas, bonus);
                employees.add(FTemp);
            }
            break;
            case 2:
            {
                System.out.print("Çalışan numarası Giriniz :");
                long PTcalisanNo= scanner.nextLong();
                scanner.nextLine();
                System.out.print("Çalışan Ad-Soyad Giriniz:");
                String PTcalisanAdSoyad= scanner.nextLine();
                int[] puanlar=PerfPuanKontrol();
                System.out.print("Çalışma Saatini Giriniz:");
                int PTcalismaSaati= scanner.nextInt();
                System.out.print("Saatlik Ücreti Giriniz :");
                double PTsaatlikUcret= scanner.nextDouble();
                Employee PTemp = new PartTimeEmployee(PTcalisanNo,PTcalisanAdSoyad,puanlar,PTcalismaSaati,PTsaatlikUcret);
                employees.add(PTemp);
            }
            break;
            case 3:
                System.out.println("----Tüm Çalışanlar Listesi----");
                for(Employee e : employees ){
                 e.printInfo();
                }
                break;
            case 4:
                System.out.println("Bulmak İstediğiniz Çalışan No Giriniz:");
                long istenenNo=scanner.nextLong();
                boolean bulundu= false;
                for(Employee e : employees ){
                    if(istenenNo==e.employeeNo){
                        e.printInfo();
                        bulundu=true;
                        break;
                    }
                }
                if(bulundu==false){
                    System.out.println("Böyle bir çalışan bulunamadı.");
                }
                break;
            case 5:
                Employee enFazlaKazanan=null ;
                double enyuksekmaas=0;
                for(Employee e : employees ) {
                    if (enyuksekmaas < e.calculateSalary()) {
                        enyuksekmaas = e.calculateSalary();
                        enFazlaKazanan=e;
                    }
                }
                if(enFazlaKazanan!=null)
                {
                enFazlaKazanan.printInfo();
                }
                break;
            case 6:
                for(Employee e :employees){
                    if(e.isSuccessful()){
                        e.printInfo();
                    }
                }
                break;
            case 7:
                System.out.println("Çalışan Sayısı:"+Employee.getEmployeeCount());
                break;
            case 0:
                menu = false;
                break;
            default:
                System.out.println("\nGeçersiz bir değer girdiniz Lüten tekrar deneyin");
                menu=true;
                break;
        }
        }
    }
    public static int[] PerfPuanKontrol(){
        int i = 0;
        int[] PerfPuan =new int[Employee.PERFORMANCE_COUNT];
        for(i=0; i< Employee.PERFORMANCE_COUNT; i++){
            System.out.print((i+1)+". Performans Puanini Giriniz:");
            int j=scanner.nextInt();
            if(j>=0&&j<=100){
                PerfPuan[i]=j;
            }
            else {
                System.out.println("Gecersiz bir deger girdiniz");
                i--;
            }
        }
        return PerfPuan;
    }
}
