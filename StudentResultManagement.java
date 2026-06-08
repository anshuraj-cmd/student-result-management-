import java.util.Scanner;

public class StudentResultManagement {

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        String name = "";
        int roll = 0;

        double s1 = 0;
        double s2 = 0;
        double s3 = 0;
        double s4 = 0;
        double s5 = 0;
    

        int choice;

        do {

            System.out.println("\n===== STUDENT RESULT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. Display Result");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("\nEnter Student Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    roll = sc.nextInt();

                    System.out.print("Enter subject 1 Marks: ");
                    s1 = sc.nextDouble();

                    System.out.print("Enter subject 2 Marks: ");
                    s2 = sc.nextDouble();

                    System.out.print("Enter subject 3 Marks: ");
                    s3 = sc.nextDouble();

                    System.out.print("Enter subject 4 Marks: ");
                    s4 = sc.nextDouble();

                    System.out.print("Enter subject 5 Marks: ");
                    s5 = sc.nextDouble();

                    System.out.println("\nStudent Added Successfully!");
                    break;

                case 2:

                    double total = s1 + s2 + s3 + s4 + s5;
                    double percentage = total / 5;

                    System.out.println("\n===== STUDENT RESULT =====");

                    System.out.println("Student Name : " + name);
                    System.out.println("Roll Number  : " + roll);

                    System.out.println("Subject 1 Marks   : " + s1);
                    System.out.println("Subject 2 Marks   : " + s2);
                    System.out.println("Subject 3 Marks : " + s3);
                    System.out.println("Subject 4 Marks : " + s4);
                    System.out.println("Subject 5 Marks : " + s5);

                    System.out.println("Total Marks  : " + total);
                    System.out.println("Percentage   : " + percentage + "%");

                    if (percentage >= 90) {
                        System.out.println("Grade : A+");
                    }

                    else if (percentage >= 75) {
                        System.out.println("Grade : A");
                    }

                    else if (percentage >= 60) {
                        System.out.println("Grade : B");
                    }

                    else if (percentage >= 40) {
                        System.out.println("Grade : C");
                    }

                    else {
                        System.out.println("Grade : Fail");
                    }

                    break;

                case 3:

                    System.out.print("\nEnter Roll Number To Search: ");
                    int searchRoll = sc.nextInt();

                    if (searchRoll == roll) {

                        double totalMarks = s1 + s2 + s3 + s4 + s5;
                        double percentageMarks = totalMarks / 5;

                        System.out.println("\nStudent Found!");

                        System.out.println("Name       : " + name);
                        System.out.println("Roll No    : " + roll);

                        System.out.println("Percentage : " + percentageMarks + "%");
                    }

                    else {
                        System.out.println("Student Not Found!");
                    }

                    break;

                case 4:

                    System.out.println("\nThank You!");
                    break;

                default:

                    System.out.println("\nInvalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}