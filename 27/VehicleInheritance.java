class Vehicle {
    void show() {
        System.out.println("This is a Vehicle");
    }
}

class Car extends Vehicle {
    void display() {
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {
    void display() {
        System.out.println("This is a Bike");
    }
}

class Truck extends Vehicle {
    void display() {
        System.out.println("This is a Truck");
    }
}

public class VehicleInheritance {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();
        Truck t = new Truck();

        c.display();
        b.display();
        t.display();
    }
}