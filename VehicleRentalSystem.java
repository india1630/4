import java.util.Scanner;

interface Rentable {
    double calculateRent(int hours);
}

abstract class Vehicle implements Rentable {
    protected String model;
    protected double hourlyRate;

    public Vehicle(String model, double hourlyRate) {
        this.model = model;
        this.hourlyRate = hourlyRate;
    }

    public String getModel() {
        return model;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public abstract String getType();
}

class Car extends Vehicle {
    public Car(String model) {
        super(model, 25.0);
    }

    @Override
    public double calculateRent(int hours) {
        return hours * hourlyRate;
    }

    @Override
    public String getType() {
        return "Car";
    }
}

class Bike extends Vehicle {
    public Bike(String model) {
        super(model, 10.0);
    }

    @Override
    public double calculateRent(int hours) {
        return hours * hourlyRate;
    }

    @Override
    public String getType() {
        return "Bike";
    }
}

class Truck extends Vehicle {
    private static final double HEAVY_FEE = 20.0;

    public Truck(String model) {
        super(model, 45.0);
    }

    @Override
    public double calculateRent(int hours) {
        return (hours * hourlyRate) + HEAVY_FEE;
    }

    @Override
    public String getType() {
        return "Truck";
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Rent a Car ($25/hr)");
            System.out.println("2. Rent a Bike ($10/hr)");
            System.out.println("3. Rent a Truck ($45/hr + $20 flat fee)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter customer name: ");
                String customer = sc.nextLine().trim();

                System.out.print("Enter vehicle model: ");
                String model = sc.nextLine().trim();

                System.out.print("Enter rental hours: ");
                int hours = sc.nextInt();
                sc.nextLine();

                if (hours <= 0) {
                    System.out.println("Hours must be greater than 0.");
                    continue;
                }

                Vehicle vehicle;
                if (choice == 1) {
                    vehicle = new Car(model);
                } else if (choice == 2) {
                    vehicle = new Bike(model);
                } else {
                    vehicle = new Truck(model);
                }

                printInvoice(customer, vehicle, hours);
            } else if (choice == 4) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();
    }

    static void printInvoice(String customer, Vehicle vehicle, int hours) {
        double total = vehicle.calculateRent(hours);
        System.out.println("\n--- Customer Invoice ---");
        System.out.println("Customer     : " + customer);
        System.out.println("Vehicle Type : " + vehicle.getType());
        System.out.println("Model        : " + vehicle.getModel());
        System.out.printf("Hourly Rate  : %.2f%n", vehicle.getHourlyRate());
        System.out.println("Hours Rented : " + hours);
        System.out.printf("Total Rent   : %.2f%n", total);
        System.out.println("------------------------");
    }
}
