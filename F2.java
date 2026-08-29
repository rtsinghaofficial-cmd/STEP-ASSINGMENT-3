class Employee {
    private int empId;
    private String empName;
    private double salary;

    Employee(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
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

class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "A", 40000);
        Employee e2 = new ManagerEmployee(2, "B", 70000, 8000);
        Employee e3 = new InternEmployee(3, "C", 12000, 10000);

        printPay(e1);
        printPay(e2);
        printPay(e3);
    }

    static void printPay(Employee e) {
        if (e instanceof ManagerEmployee)
            System.out.println("Manager effective pay: Rs " +
                    ((ManagerEmployee)e).effectiveSalary());
        else if (e instanceof InternEmployee)
            System.out.println("Intern effective pay: Rs " +
                    ((InternEmployee)e).effectiveSalary());
        else
            System.out.println("Plain employee pay: Rs " +
                    e.getSalary());
    }
}