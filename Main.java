import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjects = input.nextInt();

        Student student = new Student(id, name, subjects);

        int choice;

        do {
            System.out.println("\n1- Add Grade");
            System.out.println("2- Calculate Average");
            System.out.println("3- Show Report");
            System.out.println("4- Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter grade: ");
                    double grade = input.nextDouble();
                    student.AddGrade(grade);
                    break;

                case 2:
                    double avg = student.Average();
                    System.out.println("Average = " + avg);
                    break;

                case 3:
                    student.Report();
                    break;

                case 4:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        input.close();
    }
}