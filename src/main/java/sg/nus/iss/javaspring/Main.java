package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
PositiveNumber pn = new PositiveNumber();
    int[]arr ={20,-1,2};
        for(int i=0;i<arr.length;i++) {
            if (pn.setN(arr[i])) {
                System.out.println("Update Success,N is now "+pn.getN());
            }
            else  {
                System.out.println("Update Fail,N is still "+pn.getN());
            }
        }
    }
}