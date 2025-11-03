import java.util.*;
class Employee {
    int id;
    String name, dept;
    Employee(int id, String name, String dept) {
        this.id = id; this.name = name; this.dept = dept;
    }
    public String toString() {
        return "[" + id + "] " + name + " (" + dept + ")";
    }
}
class ClearanceItem {
    String department, item, status;
    ClearanceItem(String department, String item) {
        this.department = department;
        this.item = item;
        this.status = "Pending";
    }
    public String toString() {
        return department + " - " + item + " : " + status;
    }
}
class ExitRequest {
    int id; Employee emp; String reason; String status;
    ArrayList<ClearanceItem> items = new ArrayList<>();
    ExitRequest(int id, Employee emp, String reason) {
        this.id = id; this.emp = emp; this.reason = reason;
        this.status = "In Clearance";
        items.add(new ClearanceItem("IT", "Laptop return"));
        items.add(new ClearanceItem("Finance", "Final Settlement"));
        items.add(new ClearanceItem("Admin", "ID Card return"));
    }
    void approveAll() {
        for (ClearanceItem i : items) i.status = "Approved";
        status = "Cleared";
    }
    public String toString() {
        return "ExitRequest[" + id + "] for " + emp.name + " - " + status;
    }
}
public class ExitTracker {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> employees = new ArrayList<>();
    static ArrayList<ExitRequest> requests = new ArrayList<>();
    static int empId = 1, reqId = 1;
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Employee Exit & Clearance Tracker ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Create Exit Request");
            System.out.println("3. View Requests");
            System.out.println("4. Approve Clearance");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1 -> addEmployee();
                case 2 -> createExitRequest();
                case 3 -> viewRequests();
                case 4 -> approveClearance();
                case 0 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    static void addEmployee() {
        System.out.print("Enter name: "); String n = sc.nextLine();
        System.out.print("Enter department: "); String d = sc.nextLine();
        employees.add(new Employee(empId++, n, d));
        System.out.println("Employee added successfully!");
    }
    static void createExitRequest() {
        if (employees.isEmpty()) {
            System.out.println("No employees available!");
            return;
        }
        System.out.println("Available Employees:");
        for (Employee e : employees) System.out.println(e);
        System.out.print("Enter Employee ID: "); int id = sc.nextInt(); sc.nextLine();
        Employee emp = employees.stream().filter(e -> e.id == id).findFirst().orElse(null);
        if (emp == null) { System.out.println("Invalid ID!"); return; }
        System.out.print("Enter reason for exit: "); String r = sc.nextLine();
        requests.add(new ExitRequest(reqId++, emp, r));
        System.out.println("Exit Request created!");
    }
    static void viewRequests() {
        if (requests.isEmpty()) {
            System.out.println("No exit requests!");
            return;
        }
        for (ExitRequest r : requests) {
            System.out.println(r);
            for (ClearanceItem i : r.items)
                System.out.println("   -> " + i);
        }
    }
    static void approveClearance() {
        if (requests.isEmpty()) {
            System.out.println("No exit requests!");
            return;
        }
        System.out.print("Enter Exit Request ID to approve: "); int id = sc.nextInt(); sc.nextLine();
        ExitRequest r = requests.stream().filter(x -> x.id == id).findFirst().orElse(null);
        if (r == null) { System.out.println("Invalid ID!"); return; }
        r.approveAll();
        System.out.println("All clearances approved. Employee " + r.emp.name + " is cleared!");
    }
}