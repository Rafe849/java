class Employee {
    double salary() {
        return 0;
    }
}

class Manager extends Employee {
    double salary() {
        return 50000;
    }
}

class Developer extends Employee {
    double salary() {
        return 40000;
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {
        Employee e;

        e = new Manager();
        System.out.println("Manager Salary: " + e.salary());

        e = new Developer();
        System.out.println("Developer Salary: " + e.salary());
    }
}