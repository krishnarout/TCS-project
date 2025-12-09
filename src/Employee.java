public class Employee {

    private String name;
    private int age;
    private String designation;
    private int salary;

    public Employee(String name, int age, String designation, int salary) {
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }

    public static int defaultSalary(String des) {
        switch (des.toLowerCase()) {
            case "programmer": return 20000;
            case "manager": return 25000;
            case "teamlead": return 15000;
            default: return -1;
        }
    }

    public String toFileString() {
        return name + "," + age + "," + designation + "," + salary;
    }

    public static Employee fromRecord(String record) {
        String[] arr = record.split(",");
        return new Employee(
                arr[0],
                Integer.parseInt(arr[1]),
                arr[2],
                Integer.parseInt(arr[3])
        );
    }

    public String getName() { return name; }
    public void setSalary(int salary) { this.salary = salary; }
    public int getSalary() { return salary; }
}

