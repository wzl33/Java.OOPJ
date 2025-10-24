package sg.nus.iss.javaspring;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Course {

    private String courseName;
    private int capacity;
    List<String> enrollstudents;
    public Course() {}
    public Course(String courseName,int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.enrollstudents = new ArrayList<>();

    }
    public void enroll(String studentName) {
        enrollstudents.add(studentName);
        while (!studentName.equals("exit")){
            try{
            System.out.println("Enter student name to enroll:  ");
            Scanner sc = new Scanner(System.in);
            studentName = sc.nextLine();
                if (enrollstudents.size() >= capacity) {
                    throw new CourseFullException("Course is full! Cannot enroll more students.");
                }
                if(enrollstudents.contains(studentName)){
                    throw new AlreadyEnrollException(studentName+" is already enrolled in the course.");
                }
                enrollstudents.add(studentName);
            }   catch (CourseFullException e) {System.out.println(e.getMessage());}
            catch (AlreadyEnrollException a){System.out.println(a.getMessage());}
        }




    }

}
