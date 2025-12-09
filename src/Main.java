import java.util.*;

public class Main {

    public static <Employee> void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Raise Salary");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            List<Employee> employees = (List<Employee>) EmployeeManager.loadEmployees();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Designation: ");
                    String des = sc.nextLine();

                    int salary = Employee.defaultSalary(des);

                    if (salary == -1) {
                        System.out.println("Invalid designation!");
                        break;
                    }

                    boolean add = employees.add(new Employee());
                    EmployeeManager.saveEmployees(employees);
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    EmployeeManager.display(employees);
                    break;

                case 3:
                    System.out.print("Enter employee name: ");
                    String target = sc.nextLine();

                    boolean found = false;

                    for (Employee emp : employees) {
                        if (emp.getName().equalsIgnoreCase(target)) {
                            found = true;
                            System.out.print("Raise % (1-10): ");
                            int per = sc.nextInt();
                            sc.nextLine();

                            if (per < 1 || per > 10) {
                                System.out.println("Invalid percentage!");
                                break;
                            }

                            int newSalary;
                            newSalary = emp.getSalary() + (emp.getSalary() * per / 100);
                            emp.setSalary(newSalary);

                            System.out.println("Updated salary: " + newSalary);
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found.");
                    }

                    EmployeeManager.saveEmployees(employees);
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

