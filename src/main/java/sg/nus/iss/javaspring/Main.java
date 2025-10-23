package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
    Adder adder = new Adder();
    System.out.println("Adding two integers");
    System.out.println("After adding: "+adder.add(1, 2));
    System.out.println("Concatenating two Strings");
    System.out.println("After Concatenating: "+adder.add("Hello","World"));
    Color red=new Color("red");
    Color blue=new Color("blue");
    Color mixed=adder.add(red,blue);
    System.out.println("After Mixed: "+mixed.getColor());
    }
}