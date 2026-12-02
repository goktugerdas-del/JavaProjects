 class PartTimeEmployee extends Employee{
     private int workedHours;
     private double hourlyRate;

     PartTimeEmployee(long employeeNo, String fullName,int[] performanceScores, int workedHours, double hourlyRate){
         super(employeeNo, fullName, performanceScores);
        this.workedHours=workedHours;
        this.hourlyRate=hourlyRate;
     }

     @Override
     public double calculateSalary(){
        double maas = workedHours * hourlyRate;
        return maas;
     }

     @Override
     public void printInfo(){
         super.printInfo();
         System.out.println("Çalışan Türü: Yarı Zamanlı:");
         System.out.println("Çalışan Çalıştığı Toplam Saat:"+workedHours);
         System.out.println("Çalışan Saatlik Ücret:"+hourlyRate);
         System.out.println("Çalışan Toplam Maaş:"+calculateSalary());
     }

 }
