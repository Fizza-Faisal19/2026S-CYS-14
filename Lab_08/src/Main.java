import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public  class Main{
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        FileWriter f = new FileWriter("Studentinfo.csv");
        f.write("Student name, Student roll_num, Total_marks, Obtained Marks, Percentage, Grade\n");

        System.out.println("Enter the number of students you want to enter: ");
        int numOfStudent = sc.nextInt();
        sc.nextLine();

        for(int i = 1; i<= numOfStudent;i++) {

            System.out.println("Enter Student name: ");
            String name = sc.nextLine();

            System.out.println("Enter student roll_num: ");
            String roll_no = sc.nextLine();

            System.out.println("Enter Obtained marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Total marks: ");
            int total = sc.nextInt();
            sc.nextLine();

            double percentage = ((double) marks / total) * 100;
            String grade;
            String Status;
            if (percentage >= 50)
                Status = "Pass";
            else
                Status = "Fail";

            if (percentage >= 90)
                grade = "A+";
            else if (percentage >= 80)
                grade = "A";
            else if (percentage >= 70)
                grade = "B";
            else if (percentage >= 60)
                grade = "C";
            else if (percentage >= 50)
                grade = "D";
            else if (percentage >= 40)
                grade = "E";
            else
                grade = "F";
            System.out.println("Percentage: " + percentage + "%Grade: " + " " + Status);

            f.write(name + "," + roll_no + "," + marks + "," + total + "," + grade + "," + percentage + "%," + System.lineSeparator());

        }

        f.close();
        sc.close();
    }
}
