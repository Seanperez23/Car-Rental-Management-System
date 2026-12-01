// ABSTRACT CLASS
public abstract class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double dailyRate;
    private boolean available;

    public Vehicle(String vehicleId, String brand, String model, double dailyRate) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // ABSTRACTION
    public abstract String getVehicleType();

    @Override
    public String toString() {
        String status = available ? "Available" : "Rented";

        return String.format(
            "[%s] %s %s (%s) - PHP %,.2f/day [%s]",
            vehicleId, brand, model, getVehicleType(), dailyRate, status
        );
    }
}
