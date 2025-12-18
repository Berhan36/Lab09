import java.io.*;

public class EmployeeManager {
    private Employee[] employees = new Employee[100];
    private int count = 0;

    public void loadEmployeesFromFile(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            if (data.length == 3 && count < employees.length) {
                employees[count++] = new Employee(data[0].trim(), data[1].trim(), data[2].trim());
            }
        }
        reader.close();
    }

    public void displayEmployees() {
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i].toString());
        }
    }

    public void addEmployee(String name, String department, String email, String filePath) throws IOException {
        if (count < employees.length) {
            Employee newEmp = new Employee(name, department, email);
            employees[count++] = newEmp;

            PrintWriter writer = new PrintWriter(new FileWriter(filePath, true));
            writer.println(name + "," + department + "," + email);
            writer.close();
        }
    }

    public void searchEmployee(String name) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getName().equalsIgnoreCase(name)) {
                System.out.println(employees[i].toString());
                return;
            }
        }
        System.out.println("Employee not found.");
    }
}