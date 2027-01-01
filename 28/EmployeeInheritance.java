class Employee {
    String name;
    int id;

    Employee(String n, int i) {
        name = n;
        id = i;
    }
}

class Manager extends Employee {
    Manager(String n, int i) {
        super(n, i);
    }

    void display() {
        System.out.println("Manager: " + name);
        System.out.println("ID: " + id);
    }
}

class Developer extends Employee {
    Developer(String n, int i) {
        super(n, i);
    }

    void display() {
        System.out.println("Developer: " + name);
        System.out.println("ID: " + id);
    }
}

public class EmployeeInheritance {
    public static void main(String[] args) {
        Manager m = new Manager("Rahim", 101);
        Developer d = new Developer("Karim", 102);

        m.display();
        d.display();
    }
}