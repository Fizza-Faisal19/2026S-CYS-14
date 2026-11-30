package Association;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        Teacher t = new Teacher();
//        t.display();
        t.s = s1;
        t.display();
    }
}
