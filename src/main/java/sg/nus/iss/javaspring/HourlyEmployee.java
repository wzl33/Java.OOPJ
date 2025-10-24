package sg.nus.iss.javaspring;

public class HourlyEmployee extends Employee {
    private int hours;
    private double hourlyRate;
    public HourlyEmployee(){}
    public HourlyEmployee(String name,int hours, double hourlyRate) {
        super.name = name;
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double earnings() {
    basePay=hourlyRate*hours;
    return basePay;
    }
}
