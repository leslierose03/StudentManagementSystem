import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static int Choice;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int password = 2025;
        System.out.println(" Welcome To Student Menagement System ");
        System.out.print("Enter Password : ");
        int passWord = sc.nextInt();
        StudentManager manager = new StudentManager();
        int choice = 0;
        if (password == passWord) {
            do {
                System.out.println("\n=========Student Menagment System==========\n");
                System.out.println("1. Add Student");
                System.out.println("2. Remove Student");
                System.out.println("3. update Student");
                System.out.println("4. Display All Student");
                System.out.println("5. Exit\n");
                System.out.println("Enter choice : ");
               int ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        System.out.println("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.println("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Grade: ");
                        String grade = sc.nextLine();

                        Student student = new Student(id, name, age, grade);
                        manager.addStudent(student);
                        break;

                    case 2:
                        System.out.println("enter student ID to remove: ");
                        int removeId = sc.nextInt();
                        manager.removeStudent(removeId);
                        break;

                    case 3:
                        System.out.println("enter student ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        System.out.println("enter New Name: ");
                        String newName = sc.nextLine();
                        System.out.println("enter new Age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();
                        System.out.println("enter New Grade: ");
                        String newGrade = sc.nextLine();

                        manager.updateStudent(updateId, newName, newAge, newGrade);
                        break;
                    case 4:
                        manager.displayAllStudents();
                        break;
                    case 5:
                        System.out.println(" Exiting System...Goodbye!");
                        break;

                    default:
                        System.out.println(" Invalid choice! Try again. ");
                }
            } while (choice!= 5);
            sc.close();
        }
    }
}

