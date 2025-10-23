package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        SyncEngine syncEng = new SyncEngine();
        System.out.println("** Adding to SyncEngine...");
// add contact
        syncEng.add(new Contact("Jeremy", "90111222", "jeremy@door.com"));
        syncEng.add(new Note("Rush", "B site"));
        syncEng.add(new Event("Rick", "Shanghai","2014","4","2","23","3"));
// sync test
        System.out.println("\n** SyncEngine test...");
        syncEng.testSync();
    }
}