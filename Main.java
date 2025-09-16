import java.util.Scanner;

class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

abstract class Ride {
    private String driverName;
    private String vehicleNumber;
    private double distance;

    public Ride(String driverName, String vehicleNumber, double distance) {
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.distance = distance;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public double getDistance() {
        return distance;
    }

    public abstract double calculateFare();

    public void displayDetails() {
        System.out.println("Driver: " + getDriverName());
        System.out.println("Vehicle No: " + getVehicleNumber());
        System.out.println("Distance: " + getDistance() + " km");
        System.out.printf("Fare: ₹%.2f\n", calculateFare());
    }
}

class BikeRide extends Ride {
    public BikeRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 10;
    }
}

class CarRide extends Ride {
    public CarRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 20;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Enter ride type (bike or car):");
            String rideType = scanner.nextLine();

            System.out.println("Enter distance in kilometers:");
            double distance = scanner.nextDouble();

            if (distance <= 0) {
                System.out.println("Error: Distance must be a positive number.");
                scanner.close();
                return;
            }

            Ride ride;

            if (rideType.equalsIgnoreCase("bike")) {
                ride = new BikeRide("Ravi Kumar", "KA-01-AB-1234", distance);
            } else if (rideType.equalsIgnoreCase("car")) {
                ride = new CarRide("Sunita Sharma", "MH-02-CD-5678", distance);
            } else {
                throw new InvalidRideTypeException("Invalid ride type entered. Please choose 'bike' or 'car'.");
            }

            System.out.println("\n--- Ride Details ---");
            ride.displayDetails();

        } catch (InvalidRideTypeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred. Please enter valid input.");
        } finally {
            scanner.close();
        }
    }
}
