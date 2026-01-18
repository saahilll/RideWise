import exception.NoDriverAvailableException;
import model.*;
import service.*;
import strategy.*;
import util.IdGenerator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize Services
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();
        
        // Using Default Strategy and Pricing
        RideService rideService = new RideService(
            new NearestDriverStrategy(), 
            new DefaultFareStrategy()
        );

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to RideWise!");

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");
            System.out.print("Select an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addRider(scanner, riderService);
                    break;
                case 2:
                    addDriver(scanner, driverService);
                    break;
                case 3:
                    viewDrivers(driverService);
                    break;
                case 4:
                    requestRide(scanner, riderService, driverService, rideService);
                    break;
                case 5:
                    completeRide(scanner, rideService);
                    break;
                case 6:
                    viewRideHistory(rideService);
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using RideWise!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    // --- Helper Methods to keep Main clean ---

    private static void addRider(Scanner scanner, RiderService riderService) {
        System.out.print("Enter Rider Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter X Coordinate: ");
        int x = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Y Coordinate: ");
        int y = Integer.parseInt(scanner.nextLine());

        Rider rider = new Rider(IdGenerator.generateId("USR"), name, new Location(x, y));
        riderService.registerRider(rider);
        System.out.println("Rider Registered: " + rider.getName() + " (ID: " + rider.getId() + ")");
    }

    private static void addDriver(Scanner scanner, DriverService driverService) {
        System.out.print("Enter Driver Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter X Coordinate: ");
        int x = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Y Coordinate: ");
        int y = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Vehicle Type (CAR, BIKE, AUTO): ");
        String typeStr = scanner.nextLine().toUpperCase();
        
        try {
            VehicleType type = VehicleType.valueOf(typeStr);
            Driver driver = new Driver(IdGenerator.generateId("DRV"), name, new Location(x, y), type);
            driverService.registerDriver(driver);
            System.out.println("Driver Registered: " + driver.getName() + " (ID: " + driver.getId() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Vehicle Type. Driver not added.");
        }
    }

    private static void viewDrivers(DriverService driverService) {
        System.out.println("\n--- Available Drivers ---");
        for (Driver d : driverService.getAllDrivers()) {
            if (d.isAvailable()) {
                System.out.println(d.getId() + " | " + d.getName() + " | " + d.getVehicleType() + " | Loc: " + d.getCurrentLocation());
            }
        }
    }

    private static void requestRide(Scanner scanner, RiderService riderService, DriverService driverService, RideService rideService) {
        System.out.print("Enter Rider ID: ");
        String riderId = scanner.nextLine();
        Rider rider = riderService.getRider(riderId);
        
        if (rider == null) {
            System.out.println("Rider not found!");
            return;
        }

        System.out.print("Enter Destination X: ");
        int dx = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Destination Y: ");
        int dy = Integer.parseInt(scanner.nextLine());

        try {
            Ride ride = rideService.requestRide(rider, rider.getLocation(), new Location(dx, dy), driverService);
            System.out.println("Ride Started! ID: " + ride.getId());
            System.out.println("Driver: " + ride.getDriver().getName());
        } catch (NoDriverAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void completeRide(Scanner scanner, RideService rideService) {
        System.out.print("Enter Ride ID to complete: ");
        String rideId = scanner.nextLine();
        
        FareReceipt receipt = rideService.completeRide(rideId);
        if (receipt != null) {
            System.out.println("Ride Completed!");
            System.out.println(receipt);
        }
    }
    
    private static void viewRideHistory(RideService rideService) {
        System.out.println("\n--- Ride History ---");
        for (Ride r : rideService.getAllRides().values()) {
            System.out.println("ID: " + r.getId() + 
                               " | Rider: " + r.getRider().getName() + 
                               " | Driver: " + (r.getDriver() != null ? r.getDriver().getName() : "None") +
                               " | Status: " + r.getStatus() + 
                               " | Fare: " + (r.getFare() != null ? "$" + r.getFare() : "N/A"));
        }
    }
}