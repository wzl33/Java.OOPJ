package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
    int[]arr = {4,6,8,-2,4,-1,5,-10,2,1};
    IntList list=new IntList(arr);
    list.print();
    System.out.println(list.getMean());
    list.removeFront(2);
    list.print();
    list.removeBack(3);
    list.print();
    }
}