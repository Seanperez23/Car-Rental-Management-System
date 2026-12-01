// INHERITANCE
public class Car extends Vehicle {
    private String vehicleClass;

    public Car(String vehicleId, String brand, String model,
               double dailyRate, String vehicleClass) {
        super(vehicleId, brand, model, dailyRate);
        this.vehicleClass = vehicleClass;
    }

    public String getVehicleClass() {
        return vehicleClass;
    }

    // POLYMORPHISM
    @Override
    public String getVehicleType() {
        return "Car - " + vehicleClass;
    }
}
