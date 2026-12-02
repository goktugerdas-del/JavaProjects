class Employee {
     protected long employeeNo;
     protected String fullName;
     protected int[] performanceScores;
     protected static int employeeCount = 0;
     public static final int PERFORMANCE_COUNT = 3;

     Employee(long employeeNo, String fullName, int[] performanceScores){
         this.employeeNo=employeeNo;
         this.fullName=fullName;
         this.performanceScores=performanceScores.clone();
         employeeCount++;
     }
     public double calculatePerformanceAverage(){
          double sum = 0;
          for(int i=0;i<PERFORMANCE_COUNT;i++){
               sum = sum + performanceScores[i];
          }
          return sum/PERFORMANCE_COUNT ;
     }
     public int getHighestPerformance(){
          int enbuyukPuan=0;
         for(int i=0;i<PERFORMANCE_COUNT;i++){
    if(enbuyukPuan<performanceScores[i])
    {
         enbuyukPuan=performanceScores[i];
    }
         }
         return enbuyukPuan;
     }
     public boolean isSuccessful(){
          if(calculatePerformanceAverage()>=70){
               return true;
          }
          else {
               return false;
          }
     }
     public boolean isSuccessful(double limit){
          if(calculatePerformanceAverage()>=limit){
               return true;
          }
          else {
               return false;
          }
     }
     public double calculateSalary(){
          return 0;
     }
     public void printInfo(){
          System.out.println("\nÇalışan No:"+employeeNo);
          System.out.println("Çalışan Ad Soyad:"+fullName);
          System.out.print("Çalışan Performans Puanları:");
          for(int i=0;i<PERFORMANCE_COUNT;i++){
          System.out.print(" "+performanceScores[i]);
          }
          System.out.println("\nÇalışan Performans Ortalaması:"+calculatePerformanceAverage());
          if(isSuccessful()){
               System.out.println("Çalışan Başarılı");
          }
          else{
               System.out.println("Çalışan Başarısız");
          }
          System.out.println("Bu Çalışanın En Buyuk Performans Puanı:"+getHighestPerformance());
     }
     public static int getEmployeeCount(){
          return employeeCount;
     }
 }
