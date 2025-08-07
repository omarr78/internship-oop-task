package task1.vehicle;

import task1.fuel.*;

import java.util.Map;

public class VehicleFactory {

    public static Vehicle createVehicle(String regNum, VehicleTypes vehicleTypes, FuelTypes fuelTypes, Map<String, Object> features) {
        VehicleType vehicleType;
        vehicleType = switch(vehicleTypes) {
            case CAR -> new Car();
            case TRUCK -> new Truck();
            case MOTORCYCLE -> new Motorcycle();
        };

        FuelType fuelType;
        fuelType = switch(fuelTypes) {
            case PETROL-> new Petrol();
            case DIESEL -> new Diesel();
            case ELECTRIC -> new Electric();
            case HYBRID -> new Hybrid();
        };
        return new Vehicle(regNum, vehicleType, fuelType, features);
    }
}
