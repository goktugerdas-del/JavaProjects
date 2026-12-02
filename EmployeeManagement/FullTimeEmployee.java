class FullTimeEmployee extends Employee {
    private double baseSalary;
    private double bonus;

    public FullTimeEmployee(long employeeNo, String fullName,int[] performanceScores, double baseSalary, double bonus){
        super(employeeNo, fullName, performanceScores);
        this.baseSalary=baseSalary;
        this.bonus=bonus;

    }
    @Override
    public double calculateSalary(){
       double maas = baseSalary + bonus;
       return maas;
    }

    @Override
    public void printInfo(){
        super.printInfo();
        System.out.println("Çalışan Türü: Tam Zamanlı");
        System.out.println("Çalışan Temel Maaş:"+baseSalary);
        System.out.println("Çalışan Bonusu:"+bonus);
        System.out.println("Çalışan Toplam Maaş'ı:"+calculateSalary());
    }

}
