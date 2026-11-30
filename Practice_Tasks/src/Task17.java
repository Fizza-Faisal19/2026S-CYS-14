class Student {

    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double average() {
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }

        return (double) sum / marks.length;
    }

    String grade() {
        double avg = average();

        if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else if (avg >= 50)
            return "D";
        else
            return "F";
    }
}

public class Task17 {
    public static void main(String[] args) {

        Student[] students = {
                new Student("Ali", new int[]{85, 90, 80}),
                new Student("Sara", new int[]{95, 92, 88}),
                new Student("Ahmed", new int[]{70, 75, 80})
        };

        Student topper = students[0];

        for (int i = 0; i < students.length; i++) {

            System.out.println("Name: " + students[i].name);
            System.out.println("Average: " + students[i].average());
            System.out.println("Grade: " + students[i].grade());

            if (students[i].average() > topper.average()) {
                topper = students[i];
            }
        }

        System.out.println("Topper: " + topper.name);
    }
}