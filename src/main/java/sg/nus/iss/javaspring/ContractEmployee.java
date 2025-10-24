package sg.nus.iss.javaspring;

public class ContractEmployee extends Employee {
    private double projectFee;
    public ContractEmployee() {}
    public ContractEmployee(String name,double projectFee) {
        super.name = name;
        this.projectFee=projectFee;
    }
    @Override
    public double earnings() {
        basePay=projectFee;
        return basePay;
    }
}
