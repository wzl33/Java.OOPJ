package sg.nus.iss.javaspring;

import java.util.Scanner;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        Course course = new Course("ccb",2);
        System.out.println("Enter student name to enroll:  ");
        Scanner input = new Scanner(System.in);
        course.enroll(input.nextLine());
        }
    }
