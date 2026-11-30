package Association03;

public class result {
    public static void main(String[] args) {

        Courses OOPs = new Courses("OOPs");
        Courses DLD = new Courses("DLD");
        Student1 a = new Student1("Fizza", OOPs,DLD );
        a.display();
    }
}