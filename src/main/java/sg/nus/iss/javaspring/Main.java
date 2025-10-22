package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
    LED_Lamp l = new LED_Lamp();
    l.showLight(0);
    l.showLight(1);
    l.showLight(2);
    l.showLight(3);
    l.showLight(0);

    }
}