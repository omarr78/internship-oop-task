package task1.vehicle;

import task1.fuel.FuelType;

import java.util.Map;

public class Vehicle {
    private String registrationNumber;
    private VehicleType vehicleType; // e.g., Car, Motorcycle, Truck
    private FuelType fuelType; // Petrol, Diesel, Electric, Hybrid
    private boolean isAvailable;
    private Map<String, Object> features; // e.g., sunroof, cargo capacity, etc.

    Vehicle(String regNum, VehicleType vehicleType, FuelType fuel, Map<String, Object> features) {
        this.registrationNumber = regNum;
        this.vehicleType = vehicleType;
        this.fuelType = fuel;
        this.isAvailable = true;
        this.features = features;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public Map<String, Object> getFeatures() {
        return features;
    }

    public void setFeatures(Map<String, Object> features) {
        this.features = features;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", vehicleType=" + vehicleType +
                ", fuelType=" + fuelType +
                ", isAvailable=" + isAvailable +
                ", features=" + features +
                '}';
    }
}
