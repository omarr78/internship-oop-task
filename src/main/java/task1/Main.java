package task1;

import task1.data.Inventory;
import task1.order.Order;
import task1.order.OrderFactory;
import task1.order.OrderManagement;
import task1.vehicle.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static task1.vehicle.VehicleTypes.CAR;
import static task1.vehicle.VehicleTypes.TRUCK;

public class Main {
    public static void main(String[] args) {
        OrderManagement orderManagement = new OrderManagement();

        // Example order for a Car with sunroof and automatic transmission
        Map<String, Object> carFeatures = new HashMap<>();
        carFeatures.put("sunroof", true);
        carFeatures.put("transmission", "Automatic");

        Order order1 = OrderFactory.createOrder(CAR,carFeatures);
//        orderManagement.placeOrder(order1);

        // Example order for a Truck with cargo capacity 1500
        Map<String, Object> truckFeatures = new HashMap<>();
        truckFeatures.put("cargoCapacity", 1500);
        Order order2 = OrderFactory.createOrder(TRUCK,truckFeatures);

        orderManagement.placeOrder(order2);

        Inventory inventory = new Inventory();


        // just for testing

        System.out.println(inventory.getInventory());

        List<Vehicle> carVehicles =  inventory.getVehiclesByType(new Car());
        for(Vehicle vehicle : carVehicles) {
            System.out.println(vehicle);
        }

        List<Vehicle> truckVehicles =  inventory.getVehiclesByType(new Truck());
        for(Vehicle vehicle : truckVehicles) {
            System.out.println(vehicle);
        }

        List<Vehicle> motorcycleVehicles =  inventory.getVehiclesByType(new Motorcycle());
        for(Vehicle vehicle : motorcycleVehicles) {
            System.out.println(vehicle);
        }
    }
}
