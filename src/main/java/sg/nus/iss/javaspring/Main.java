package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        Person_v3 john = new Person_v3("John", 1972, 'm', "Teacher");
        Person_v3 mary = new Person_v3("Mary", 1923, 'f', "Programmer");
        Person_v3 harry = new Person_v3("Harry", 1992, 'm', "Doctor");
        Person_v3 jane = new Person_v3("Jane", 1423, 'f', "Scientist");

        john.intro();
        mary.intro();
        harry.intro();
        jane.intro();

    }
}