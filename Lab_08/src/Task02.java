import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task02 {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        FileWriter fw = new FileWriter("Students.csv");
        fw.write("Name,Roll No,Total,Obtained,Percentage,Grade,Status\n");

        System.out.print("How many students? ");
        int n = sc.nextInt();
        sc.nextLine();


        for (int i = 0; i <= n; i++) {
            System.out.print("Enter Student name : ");
            String name = sc.nextLine();

            System.out.print("Roll No: ");
            String roll = sc.nextLine();

            System.out.print("Total Marks: ");
            double total = sc.nextDouble();

            System.out.print("Obtained Marks: ");
            double obtained = sc.nextDouble();
            sc.nextLine();

            double percentage = (obtained / total) * 100;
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

            fw.write(name + "," + roll + "," + total + "," + obtained + "," + percentage + "%," + grade + "," + Status + "\n");
            fw.close();

        }
    }
}
