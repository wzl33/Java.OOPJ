package sg.nus.iss.javaspring;

import java.time.*;
public class Person_v3 {
    private String name;
    private int yob;
    private  char gender;
    private String job;
    public Person_v3(String name, int yob, char gender, String job) {
        this.name = name;
        this.yob = yob;
        this.gender = gender;
        this.job = job;
    }
    public Person_v3() {}
    int time= LocalDate.now().getYear();


    public void intro() {
        if (gender == 'f'||gender =='F'){
            System.out.println(name+", "+job+".");
        }
        else{
            int age =time-yob;
            System.out.println(name+", "+age+", "+job+".");
        }
    }
}
