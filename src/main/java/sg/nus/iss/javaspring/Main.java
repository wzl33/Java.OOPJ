package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
    Shape C=new Circle(3,"blue");
    System.out.println(C.getColor());
    System.out.println(C.getType());
    System.out.println(C.area());
    Shape T=new Triangle(4,2,"red");
    System.out.println(T.getColor());
    System.out.println(T.getType());
    System.out.println(T.area());
    }
}