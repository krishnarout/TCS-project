import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    private static final String FILE_PATH = "data/employees.txt";

    public static List<Employee> loadEmployees() {
        List<Employee> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader('c/document/data.txt'))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Employee.fromRecord(line));
            }
        } catch (IOException ignored) {}

        return list;
    }

    public static void saveEmployees(List<Employee> employees) {
        try (PrintWriter pw = new PrintWriter(new FileWriter('c/document/data.txt'))) {
            for (Employee emp : employees) {
                pw.println(emp.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving employees.");
        }
    }

    public static void display(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (Employee emp : employees) {
            System.out.println(emp.toFileString());
        }
    }
}

