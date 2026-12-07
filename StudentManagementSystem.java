
import java.util.Scanner;

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[50];
        int[] rollNumbers = new int[50];
        int[] marks = new int[50];

        int count = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count < 50) {

                        System.out.print("Enter Student Name: ");
                        names[count] = sc.nextLine();

                        System.out.print("Enter Roll Number: ");
                        rollNumbers[count] = sc.nextInt();

                        System.out.print("Enter Marks: ");
                        marks[count] = sc.nextInt();

                        if (marks[count] >= 0 && marks[count] <= 100) {
                            count++;
                            System.out.println("Student Added Successfully!");
                        } else {
                            System.out.println("Invalid Marks! Enter marks between 0 and 100.");
                        }
                    } else {
                        System.out.println("Student limit reached!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Student Records Found!");
                    } else {

                        System.out.println("\n----- STUDENT DETAILS -----");

                        for (int i = 0; i < count; i++) {

                            System.out.println("Name: " + names[i]);
                            System.out.println("Roll Number: " + rollNumbers[i]);
                            System.out.println("Marks: " + marks[i]);

                            if (marks[i] >= 90) {
                                System.out.println("Grade: A");
                            } else if (marks[i] >= 75) {
                                System.out.println("Grade: B");
                            } else if (marks[i] >= 50) {
                                System.out.println("Grade: C");
                            } else {
                                System.out.println("Grade: Fail");
                            }

                            System.out.println("---------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
