// RENTAL CLASS
public class Rental {
    private Vehicle vehicle;
    private int rentalDays;
    private double totalAmount;

    public Rental(Vehicle vehicle, int rentalDays) {
        this.vehicle = vehicle;
        this.rentalDays = rentalDays;
        this.totalAmount = vehicle.getDailyRate() * rentalDays;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void displayRental() {
        System.out.println("----------------------------------------");
        System.out.println("Vehicle ID: " + vehicle.getVehicleId());
        System.out.println("Vehicle: " + vehicle.getBrand() + " " + vehicle.getModel());
        System.out.println("Rental Days: " + rentalDays);
        System.out.printf("Daily Rate: PHP %,.2f%n", vehicle.getDailyRate());
        System.out.printf("Total Amount: PHP %,.2f%n", totalAmount);
        System.out.println("----------------------------------------");
    }
}
