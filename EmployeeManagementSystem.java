// EmployeeManagementSystem.java
import java.io.*;
import java.util.*;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class EmployeeManagementSystem {
    private static final String fileName = "employees.ser";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Show Employees");
            System.out.println("3. Sort Employees by Name");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    showEmployees();
                    break;
                case 3:
                    sortEmployeesByName();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addEmployee(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, salary);

        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(fileName, true) {
                    protected void writeStreamHeader() throws IOException {
                        if (new File(fileName).length() == 0) {
                            super.writeStreamHeader();
                        } else {
                            reset();
                        }
                    }
                })) {
            out.writeObject(emp);
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void showEmployees() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            System.out.println("\n--- Employee List ---");
            while (true) {
                Employee e = (Employee) in.readObject();
                System.out.println(e);
            }
        } catch (EOFException e) {
            // End of file reached
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static void sortEmployeesByName() {
        List<Employee> employees = new ArrayList<>();

        // Read all employees
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            while (true) {
                Employee e = (Employee) in.readObject();
                employees.add(e);
            }
        } catch (EOFException e) {
            // End of file reached
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        // Sort using Lambda expression by name
        employees.sort((e1, e2) -> e1.name.compareToIgnoreCase(e2.name));

        System.out.println("\n--- Employees Sorted by Name ---");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
