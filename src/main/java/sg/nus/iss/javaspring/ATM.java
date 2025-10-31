package sg.nus.iss.javaspring;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        System.out.println("input a withdrawal");
        try {
            int balance=500;
            Scanner sc=new Scanner(System.in);
            int withdraw=sc.nextInt();
            if(withdraw>balance){
                throw new IllegalArgumentException();
            }

            balance=balance-withdraw;
            System.out.println("Withdrawal successful! Remaining balance: "+balance);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Insufficient balance! Withdrawal failed.");
        }

    }
}
