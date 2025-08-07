package task1.data;

import task1.vehicle.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static task1.fuel.FuelTypes.DIESEL;
import static task1.fuel.FuelTypes.PETROL;
import static task1.vehicle.VehicleTypes.*;

public class Inventory {
    private static List<Vehicle> inventory;

    static {
        inventory = new ArrayList<Vehicle>();

        Map<String, Object> carFeatures1 = new HashMap<>();
        carFeatures1.put("sunroof", true);
        carFeatures1.put("transmission", "Automatic");
        inventory.add(VehicleFactory.createVehicle("ABC123",CAR,PETROL,carFeatures1));

        Map<String, Object> carFeatures2 = new HashMap<>();
        carFeatures2.put("sunroof", true);
        carFeatures2.put("transmission", "Automatic");
        inventory.add(VehicleFactory.createVehicle("ABC123",CAR,PETROL,carFeatures2));


        Map<String, Object> truckFeatures1 = new HashMap<>();
        truckFeatures1.put("cargoCapacity", 1500);
        inventory.add(VehicleFactory.createVehicle("XYZ789",TRUCK,DIESEL,truckFeatures1));

        Map<String, Object> truckFeatures2 = new HashMap<>();
        truckFeatures2.put("cargoCapacity", 1500);
        inventory.add(VehicleFactory.createVehicle("XYZ789",TRUCK,DIESEL,truckFeatures2));

        Map<String, Object> motorcycleFeatures = new HashMap<>();
        motorcycleFeatures.put("cargoCapacity", 1500);
        inventory.add(VehicleFactory.createVehicle("XYZ789",MOTORCYCLE,DIESEL,motorcycleFeatures));
    }

    public List<Vehicle> getInventory() {
        return inventory;
    }

    public List<Vehicle> getVehiclesByType(VehicleType vehicleType) {
        if(vehicleType instanceof Car) {
            return inventory.stream().filter(vehicle -> vehicle.getVehicleType() instanceof Car).toList();
        }
        else if(vehicleType instanceof Truck){
            return inventory.stream().filter(vehicle -> vehicle.getVehicleType() instanceof Truck).toList();
        }
        else{
            return inventory.stream().filter(vehicle -> vehicle.getVehicleType() instanceof Motorcycle).toList();
        }
    }
}
