package sg.nus.iss.javaspring;

public  abstract class Employee {
    String name;
    double basePay;
    double bonus;
    double finalPay;
    public Employee() {}
    public Employee(String name, double basePay,double bonus, double finalPay) {
        this.name = name;
        this.basePay = basePay;
        this.bonus = bonus;
        this.finalPay = finalPay;
    }
    public abstract double earnings();
    public double adjustedPay(double bonus) {
        finalPay = basePay + bonus;
        return finalPay;
    }
    public String toString(){
        return "Name: " + name + ", basePay: " + basePay + ", finalPay: " + finalPay;
    }


}
