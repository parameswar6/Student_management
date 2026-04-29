import java.util.Scanner;

public class StudentManagementApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student Branch");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Roll No: ");
                    String roll = sc.nextLine();

                    System.out.print("Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Year: ");
                    int year = sc.nextInt();

                    dao.addStudent(new Student(name, roll, branch, year));
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("Roll No: ");
                    String r = sc.nextLine();

                    System.out.print("New Branch: ");
                    String b = sc.nextLine();

                    dao.updateBranch(r, b);
                    break;

                case 4:
                    System.out.print("Roll No: ");
                    String delRoll = sc.nextLine();

                    dao.deleteStudent(delRoll);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
