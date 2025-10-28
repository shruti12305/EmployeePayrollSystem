package main;
import dao.EmployeeDAO;
import model.Employee;
import java.util.*;

public class PayrollApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n--- Employee Payroll System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> {
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                        System.out.print("Position: ");
                        String pos = sc.nextLine();
                        System.out.print("Salary: ");
                        double sal = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Date of Joining (YYYY-MM-DD): ");
                        String doj = sc.nextLine();

                        Employee e = new Employee(0, name, dept, pos, sal, doj);
                        dao.addEmployee(e);
                        System.out.println("✅ Employee added successfully!");
                    }
                    case 2 -> {
                        List<Employee> list = dao.getAllEmployees();
                        for (Employee e : list) {
                            System.out.printf("%d | %s | %s | %s | %.2f | %s%n",
                                    e.getEmpId(), e.getName(), e.getDepartment(),
                                    e.getPosition(), e.getSalary(), e.getDateOfJoining());
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter Employee ID to delete: ");
                        int id = sc.nextInt();
                        dao.deleteEmployee(id);
                        System.out.println("✅ Employee deleted successfully!");
                    }
                    case 4 -> {
                        System.out.println("👋 Exiting...");
                        System.exit(0);
                    }
                    default -> System.out.println("❌ Invalid choice!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}