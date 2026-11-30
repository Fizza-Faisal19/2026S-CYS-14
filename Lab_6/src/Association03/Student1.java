package Association03;

import java.util.Arrays;

public class Student1 {
    String name;
    Courses c1;
    Courses c2;

    public Student1(String name, Courses c1, Courses c2) {
        this.c1 = c1;
        this.c2 = c2;
    }
    void display(){
        System.out.println("Student: " + name);
        System.out.println("Course 1: " + c1.name);
        System.out.println("Course 2 " + c2.name);
    }
}
