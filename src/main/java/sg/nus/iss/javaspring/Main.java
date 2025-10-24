package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        Employee[] employee =new Employee[3];
        employee[0]=new SalariedEmployee("Alice",1200);
        employee[1]=new HourlyEmployee("Bob",7,100);
        employee[2]=new SalariedEmployee("Charlie",2000);


        double[] adjustments = new double[3];
        adjustments[0]=100.0;
        adjustments[1]=-50.0;
        adjustments[2]=0.0;
        Bonus bonus = new Bonus(adjustments);
        for (int i = 0; i < employee.length; i++) {
            employee[i].earnings();
            employee[i].adjustedPay(adjustments[i]);
            System.out.println(employee[i].toString()+" adjustment: "+adjustments[i]);



        }
    }

}

