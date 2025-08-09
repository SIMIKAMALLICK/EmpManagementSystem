import java.util.Scanner;
public class Main {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 EmployeeManagementSystem system = new EmployeeManagementSystem(100);
 while (true) {
 System.out.println("\n=== Employee Management System ===");
 System.out.println("1. Add Employee");
 System.out.println("2. Display All Employees");
 System.out.println("3. Update Employee");
 System.out.println("4. Delete Employee");
 System.out.println("5. Search Employee");
 System.out.println("6. Exit");
 System.out.print("Choose an option: ");
 int choice = sc.nextInt();
 switch (choice) {
 case 1:
 System.out.print("Enter ID: ");
 int id = sc.nextInt();
 sc.nextLine();
 System.out.print("Enter Name: ");
 String name = sc.nextLine();
 System.out.print("Enter Salary: ");
 double salary = sc.nextDouble();
 Employee emp = new Employee(id, name, salary);
 system.addEmployee(emp);
 break;
 case 2:
 system.displayAll();
 break;
 case 3:
 System.out.print("Enter ID to update: ");
 int upId = sc.nextInt();
 sc.nextLine();
 System.out.print("Enter New Name: ");
 String newName = sc.nextLine();
 System.out.print("Enter New Salary: ");
 double newSalary = sc.nextDouble();
 system.updateEmployee(upId, newName, newSalary);
 break;
 case 4:
 System.out.print("Enter ID to delete: ");
 int delId = sc.nextInt();
 system.deleteEmployee(delId);
 break;
 case 5:
 System.out.print("Enter ID to search: ");
 int searchId = sc.nextInt();
 system.searchEmployee(searchId);
 break;
 case 6:
 System.out.println("Exiting program. Goodbye!");
 System.exit(0);
 default:
 System.out.println("Invalid choice. Try again.");
 }
 }
 }
}