package placement;


import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== PLACEMENT CELL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");      String name    = sc.nextLine();
                    System.out.print("Email: ");     String email   = sc.nextLine();
                    System.out.print("Branch: ");    String branch  = sc.nextLine();
                    System.out.print("CGPA: ");      double cgpa    = sc.nextDouble(); sc.nextLine();
                    System.out.print("Placed (true/false): "); boolean placed = sc.nextBoolean(); sc.nextLine();
                    System.out.print("Company: ");   String company = sc.nextLine();
                    dao.addStudent(new Student(name, email, branch, cgpa, placed, company));
                    break;

                case 2:
                    List<Student> all = dao.getAllStudents();
                    if (all.isEmpty()) System.out.println("No records.");
                    else all.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter ID: "); int sid = sc.nextInt();
                    Student found = dao.getStudentById(sid);
                    if (found != null) System.out.println(found);
                    break;

                case 4:
                    System.out.print("ID to update: ");           int uid = sc.nextInt(); sc.nextLine();
                    System.out.print("Placed (true/false): ");    boolean np = sc.nextBoolean(); sc.nextLine();
                    System.out.print("Company: ");                String nc = sc.nextLine();
                    System.out.print("New CGPA: ");               double ng = sc.nextDouble();
                    dao.updateStudent(uid, np, nc, ng);
                    break;

                case 5:
                    System.out.print("ID to delete: "); int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;

                case 6:
                    DBConnection.closeConnection();
                    sc.close();
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}