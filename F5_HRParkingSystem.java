class Employee {
    private int empId;
    private String empName;
    private double salary;

    Employee(int id, String name, double salary) {
        empId = id;
        empName = name;
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }
}

class ManagerEmployee extends Employee {
    private double teamBonus;

    ManagerEmployee(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        teamBonus = bonus;
    }

    double effectiveSalary() {
        return getSalary() + teamBonus;
    }
}

class InternEmployee extends Employee {
    private double stipendCap;

    InternEmployee(int id, String name, double salary, double cap) {
        super(id, name, salary);
        stipendCap = cap;
    }

    double effectiveSalary() {
        return Math.min(getSalary(), stipendCap);
    }
}

class ParkingSlot {
    String slotNo;
    int capacity;
    int occupiedCount;

    ParkingSlot(String slotNo, int capacity, int occupiedCount) {
        this.slotNo = slotNo;
        this.capacity = capacity;
        this.occupiedCount = occupiedCount;
    }

    void allot(String vehicleNo) {
        if (occupiedCount < capacity) {
            occupiedCount++;
            System.out.println(vehicleNo + " allotted to " + slotNo);
        }
    }
}

class CompanyEmployeeRecord {
    String name;
    String empId;
    Employee employee;
    ParkingSlot slot;

    static int totalRecords = 0;

    CompanyEmployeeRecord(String name, String empId,
                          Employee employee, ParkingSlot slot) {
        this.name = name;
        this.empId = empId;
        this.employee = employee;
        this.slot = slot;
        totalRecords++;
    }

    String fullProfile() {
        double pay;

        if (employee instanceof ManagerEmployee)
            pay = ((ManagerEmployee) employee).effectiveSalary();
        else if (employee instanceof InternEmployee)
            pay = ((InternEmployee) employee).effectiveSalary();
        else
            pay = employee.getSalary();

        String parking = (slot == null)
                ? "no parking assigned"
                : slot.slotNo;

        return name + " | Pay: Rs " + pay + " | Slot: " + parking;
    }
}

public class F5_HRParkingSystem {
    public static void main(String[] args) {

        Employee e1 =
                new ManagerEmployee(1, "Divya", 70000, 8000);

        Employee e2 =
                new Employee(2, "Karan", 40000);

        Employee e3 =
                new InternEmployee(3, "Meera", 12000, 10000);

        ParkingSlot a1 =
                new ParkingSlot("A1", 4, 0);

        ParkingSlot a2 =
                new ParkingSlot("A2", 4, 0);

        CompanyEmployeeRecord r1 =
                new CompanyEmployeeRecord("Divya", "E1", e1, a1);

        CompanyEmployeeRecord r2 =
                new CompanyEmployeeRecord("Karan", "E2", e2, a2);

        CompanyEmployeeRecord r3 =
                new CompanyEmployeeRecord("Meera", "E3", e3, null);

        System.out.println(r1.fullProfile());
        System.out.println(r2.fullProfile());
        System.out.println(r3.fullProfile());

        System.out.println("Total records: " +
                CompanyEmployeeRecord.totalRecords);
    }
}