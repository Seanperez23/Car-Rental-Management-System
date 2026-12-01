import java.util.ArrayList;
import java.util.Scanner;

// MAIN CAR RENTAL SYSTEM
public class CarRentalSystem {

    private ArrayList<Vehicle> cars;
    private ArrayList<Rental> rentals;
    private Scanner scanner;

    public CarRentalSystem() {
        cars = new ArrayList<>();
        rentals = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadInitialFleet();
    }

    // INITIAL VEHICLE INVENTORY
    private void loadInitialFleet() {
        cars.add(new Car("C1", "Toyota", "Wigo", 1400, "Hatchback"));
        cars.add(new Car("C2", "Toyota", "Vios", 2200, "Sedan"));
        cars.add(new Car("C3", "Honda", "Civic", 3200, "Sedan"));
        cars.add(new Car("C4", "Toyota", "Innova", 3500, "MPV"));
        cars.add(new Car("C5", "Mitsubishi", "Xpander", 3300, "MPV"));
        cars.add(new Car("C6", "Toyota", "Fortuner", 4500, "SUV"));
        cars.add(new Car("C7", "Mitsubishi", "Montero Sport", 4600, "SUV"));
        cars.add(new Car("C8", "Honda", "BR-V", 3000, "Compact SUV"));
        cars.add(new Car("C9", "Toyota", "Hiace Commuter", 5500, "Van"));
        cars.add(new Car("C10", "Ford", "Ranger", 4200, "Pickup Truck"));
    }

    // MAIN MENU
    public void run() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== CAR RENTAL MANAGEMENT SYSTEM ==========");
            System.out.println("1. View All Fleet Inventory");
            System.out.println("2. View Available Cars");
            System.out.println("3. Rent a Car");
            System.out.println("4. Return a Car");
            System.out.println("5. View Current Rental Records");
            System.out.println("6. Exit");
            System.out.println("==================================================");

            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    displayFleet();
                    break;

                case 2:
                    displayAvailableCars();
                    break;

                case 3:
                    rentCar();
                    break;

                case 4:
                    returnCar();
                    break;

                case 5:
                    displayRentalRecords();
                    break;

                case 6:
                    running = confirmExit();
                    break;
            }
        }

        scanner.close();
    }

    // GET VALID MENU INPUT
    private int getMenuChoice() {
        while (true) {
            System.out.print("Enter your choice (1-6): ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= 6) {
                    return choice;
                }

                System.out.println("Please enter a number from 1 to 6.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    // DISPLAY ALL VEHICLES
    private void displayFleet() {
        System.out.println("\n========== PHILIPPINE FLEET INVENTORY ==========");

        for (Vehicle car : cars) {
            System.out.println(car);
        }

        System.out.println("================================================");
    }

    // DISPLAY AVAILABLE VEHICLES
    private boolean displayAvailableCars() {
        System.out.println("\n========== AVAILABLE RENTAL CARS ==========");

        boolean found = false;

        for (Vehicle car : cars) {
            if (car.isAvailable()) {
                System.out.println(car);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Sorry, no cars are currently available.");
        }

        return found;
    }

    // DISPLAY RENTED VEHICLES
    private boolean displayRentedCars() {
        System.out.println("\n========== CURRENTLY RENTED CARS ==========");

        boolean found = false;

        for (Vehicle car : cars) {
            if (!car.isAvailable()) {
                System.out.println(car);
                found = true;
            }
        }

        if (!found) {
            System.out.println("There are currently no rented cars.");
        }

        return found;
    }

    // FIND VEHICLE USING ID
    private Vehicle findCar(String carId) {
        for (Vehicle car : cars) {
            if (car.getVehicleId().equalsIgnoreCase(carId)) {
                return car;
            }
        }

        return null;
    }

    // FIND RENTAL USING VEHICLE ID
    private Rental findRental(String carId) {
        for (Rental rental : rentals) {
            if (rental.getVehicle().getVehicleId().equalsIgnoreCase(carId)) {
                return rental;
            }
        }

        return null;
    }

    // GET VALID RENTAL DAYS
    private int getPositiveDays() {
        while (true) {
            System.out.print("Enter the number of rental days (1-30): ");
            String input = scanner.nextLine().trim();

            try {
                int days = Integer.parseInt(input);

                if (days >= 1 && days <= 30) {
                    return days;
                }

                System.out.println(
                    "Rental period must be between 1 and 30 days. Please try again."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Please enter a whole number."
                );
            }
        }
    }

    // SELECT AN AVAILABLE CAR
    private Vehicle getAvailableCar() {
        while (true) {
            System.out.print("\nEnter Vehicle ID: ");
            String carId = scanner.nextLine().trim();

            Vehicle car = findCar(carId);

            if (car == null) {
                System.out.println(
                    "Invalid Vehicle ID. Please enter a valid ID."
                );
                continue;
            }

            if (!car.isAvailable()) {
                System.out.println(
                    "This vehicle is currently rented. Please select another vehicle."
                );
                continue;
            }

            return car;
        }
    }

    // RENT A CAR
    private void rentCar() {
        if (!displayAvailableCars()) {
            return;
        }

        Vehicle car = getAvailableCar();
        int days = getPositiveDays();

        // CREATE RENTAL RECORD
        Rental rental = new Rental(car, days);
        rentals.add(rental);

        car.setAvailable(false);

        System.out.println("\n========== RENTAL CONFIRMATION ==========");
        System.out.println("Vehicle ID: " + car.getVehicleId());
        System.out.println("Vehicle: " + car.getBrand() + " " + car.getModel());
        System.out.println("Rental Days: " + days);
        System.out.printf("Daily Rate: PHP %,.2f%n", car.getDailyRate());
        System.out.printf("Total Amount: PHP %,.2f%n", rental.getTotalAmount());
        System.out.println("=========================================");
        System.out.println("Car successfully rented!");
    }

    // DISPLAY CURRENT RENTAL RECORDS
    private void displayRentalRecords() {
        System.out.println("\n========== CURRENT RENTAL RECORDS ==========");

        if (rentals.isEmpty()) {
            System.out.println("There are currently no active rental records.");
            return;
        }

        for (Rental rental : rentals) {
            rental.displayRental();
        }

        System.out.println("Total Active Rentals: " + rentals.size());
        System.out.println("============================================");
    }

    // RETURN A CAR
    private void returnCar() {
        if (!displayRentedCars()) {
            return;
        }

        while (true) {
            System.out.print("\nEnter Vehicle ID to return: ");
            String carId = scanner.nextLine().trim();

            Vehicle car = findCar(carId);

            if (car == null) {
                System.out.println(
                    "Invalid Vehicle ID. Please enter a valid ID."
                );
                continue;
            }

            if (car.isAvailable()) {
                System.out.println(
                    "This vehicle is not currently rented."
                );
                continue;
            }

            Rental rental = findRental(carId);

            if (rental != null) {
                rentals.remove(rental);
            }

            car.setAvailable(true);

            System.out.println("\n========== RETURN CONFIRMATION ==========");
            System.out.println("Vehicle: " + car.getBrand() + " " + car.getModel());
            System.out.println("Vehicle ID: " + car.getVehicleId());
            System.out.println("Car successfully returned!");
            System.out.println("=========================================");
            break;
        }
    }

    // EXIT CONFIRMATION
    private boolean confirmExit() {
        while (true) {
            System.out.println("\nAre you sure you want to exit?");
            System.out.println("1. Yes, Exit");
            System.out.println("2. No, Start New Transaction");

            System.out.print("Enter your choice (1-2): ");
            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                System.out.println("\nThank you for using our");
                System.out.println("Car Rental Management System!");
                System.out.println("Goodbye!");

                return false;
            }

            if (input.equals("2")) {
                System.out.println("\nReturning to Main Menu...");
                return true;
            }

            System.out.println("Invalid choice. Please enter 1 or 2.");
        }
    }
}
