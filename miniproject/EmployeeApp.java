import java.util.HashMap;
import java.util.Scanner;

class EmployeeRecord {
    private int id;
    private String name;
    private float pay;

    EmployeeRecord(int id, String name, float pay) {
        this.id = id;
        this.name = name;
        this.pay = pay;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    float getPay() {
        return pay;
    }

    void setName(String name) {
        this.name = name;
    }

    void setPay(float pay) {
        this.pay = pay;
    }

    @Override
    public String toString() {
        return id + "\t" + name + "\t" + pay;
    }
}

public class EmployeeApp {
    public static void main(String[] args) {
        HashMap<Integer, EmployeeRecord> employeeMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        // Initial sample employee
        EmployeeRecord e1 = new EmployeeRecord(101, "Anita", 55000.0f);
        employeeMap.put(e1.getId(), e1);

        int choice = 0;
        while (choice != 7) {
            System.out.println("\n===== Employee Management Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Modify Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. View All Employees");
            System.out.println("6. Search Employee");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (employeeMap.containsKey(id)) {
                        System.out.println("Employee ID already exists. Try another one.");
                        break;
                    }
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Employee Salary: ");
                    float salary = sc.nextFloat();
                    EmployeeRecord emp = new EmployeeRecord(id, name, salary);
                    employeeMap.put(emp.getId(), emp);
                    System.out.println("✅ Employee added successfully.");
                }
                case 2 -> {
                    System.out.print("Enter Employee ID to view: ");
                    int id = sc.nextInt();
                    if (employeeMap.containsKey(id)) {
                        System.out.println("ID\tName\tSalary");
                        System.out.println("---------------------------");
                        System.out.println(employeeMap.get(id));
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter Employee ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (employeeMap.containsKey(id)) {
                        EmployeeRecord emp = employeeMap.get(id);
                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();
                        emp.setName(name);
                        System.out.print("Enter New Salary: ");
                        float salary = sc.nextFloat();
                        emp.setPay(salary);
                        System.out.println("✅ Employee updated successfully.");
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = sc.nextInt();
                    if (employeeMap.containsKey(id)) {
                        employeeMap.remove(id);
                        System.out.println("✅ Employee deleted successfully.");
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                }
                case 5 -> {
                    System.out.println("All Employee Records:");
                    System.out.println("ID\tName\tSalary");
                    System.out.println("---------------------------");
                    for (EmployeeRecord emp : employeeMap.values()) {
                        System.out.println(emp);
                    }
                }
                case 6 -> {
                    System.out.print("Enter Employee ID to search: ");
                    int id = sc.nextInt();
                    if (employeeMap.containsKey(id)) {
                        System.out.println("ID\tName\tSalary");
                        System.out.println("---------------------------");
                        System.out.println(employeeMap.get(id));
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                }
                case 7 -> System.out.println("👋 Exiting Employee Management System...");
                default -> System.out.println("⚠️ Invalid choice, please try again.");
            }
        }
        sc.close();
        System.out.println("Thank you for using the system!");
    }
}
