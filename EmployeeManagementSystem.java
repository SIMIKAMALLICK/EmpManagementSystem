public class EmployeeManagementSystem {
 private Employee[] employees;
 private int count;
 public EmployeeManagementSystem(int size) {
 employees = new Employee[size];
 count = 0;
 }
 public void addEmployee(Employee emp) {
 if (count < employees.length) {
 employees[count] = emp;
 count++;
 System.out.println("Employee added successfully.");
 } else {
 System.out.println("Cannot add more employees. Storage is full.");
 }
 }
 public void displayAll() {
 if (count == 0) {
 System.out.println("No employees to display.");
 return;
 }
 for (int i = 0; i < count; i++) {
 employees[i].displayInfo();
 }
 }
 public void updateEmployee(int id, String name, double salary) {
 for (int i = 0; i < count; i++) {
 if (employees[i].getId() == id) {
 employees[i].setName(name);
 employees[i].setSalary(salary);
 System.out.println("Employee updated successfully.");
 return;
 }
 }
 System.out.println("Employee not found.");
 }
 public void deleteEmployee(int id) {
 for (int i = 0; i < count; i++) {
 if (employees[i].getId() == id) {
 for (int j = i; j < count - 1; j++) {
 employees[j] = employees[j + 1];
 }
 employees[--count] = null;
 System.out.println("Employee deleted successfully.");
 return;
 }
 }
 System.out.println("Employee not found.");
 }
 public void searchEmployee(int id) {
 for (int i = 0; i < count; i++) {
 if (employees[i].getId() == id) {
 employees[i].displayInfo();
 return;
 }
 }
 System.out.println("Employee not found.");
 }
}