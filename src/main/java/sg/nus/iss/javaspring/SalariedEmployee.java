package sg.nus.iss.javaspring;

public class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee() {}
    public SalariedEmployee(String name,double weeklySalary) {

        super.name = name;
        this.weeklySalary = weeklySalary;
    }
    @Override
    public double earnings() {
        basePay=weeklySalary;
        return basePay;
    }


}
