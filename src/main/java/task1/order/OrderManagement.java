package task1.order;

import task1.data.Inventory;
import task1.vehicle.Car;
import task1.vehicle.Truck;
import task1.vehicle.Vehicle;

import java.util.*;

public class OrderManagement {

    // List to store all vehicles
    private List<Vehicle> inventory;

    // Inventory stores All vehicles
    private Inventory storedInventory;

    public OrderManagement() {
        this.storedInventory = new Inventory();
        this.inventory = storedInventory.getInventory();
    }


    // Method to check availability
    public boolean checkAvailability(Order order) {
        for (Vehicle v : inventory) {
            if ((v.getVehicleType().getClass() == order.getType().getClass()) && v.isAvailable()) {
                boolean matches = true;
                for (String key : order.getDesiredFeatures().keySet()) {
                    if (!v.getFeatures().containsKey(key) ||
                            !v.getFeatures().get(key).equals(order.getDesiredFeatures().get(key))) {
                        matches = false;
                        break;
                    }
                }
                if (matches) {
                    return true;
                }
            }
        }
        return false;
    }

    public Vehicle getVehicle(Order order) {
        if(checkAvailability(order)){
            for (Vehicle v : inventory) {
                if ((v.getVehicleType().getClass() == order.getType().getClass()) && v.isAvailable()) {
                    boolean matches = true;
                    for (String key : order.getDesiredFeatures().keySet()) {
                        if (!v.getFeatures().containsKey(key) ||
                                !v.getFeatures().get(key).equals(order.getDesiredFeatures().get(key))) {
                            matches = false;
                            break;
                        }
                    }
                    if (matches) {
                        return v;
                    }
                }
            }
        }
        return null;
    }

    // Method to reserve a vehicle
    public Vehicle reserveVehicle(Order order) {
        Vehicle v = getVehicle(order);
        if(v != null) {
            v.setAvailable(false);
            return v;
        }
        return null; // No matching vehicle available
    }

    // Method to calculate price based on vehicle and features
    public double calculatePrice(Vehicle v) {
        double basePrice = 0;

        if(v.getVehicleType() instanceof Car){
            basePrice = 50;
            if (v.getFeatures().containsKey("sunroof") && (Boolean) v.getFeatures().get("sunroof")) {
                basePrice += 10;
            }
        }
        else if(v.getVehicleType() instanceof Truck) {
                basePrice = 80;
                if (v.getFeatures().containsKey("cargoCapacity")) {
                    basePrice += ((int) v.getFeatures().get("cargoCapacity")) * 0.05;
                }
        }
        else{
            basePrice = 30;
        }
        return basePrice;
    }

    // Method to place an order
    public void placeOrder(Order order) {
        if (checkAvailability(order)) {
            Vehicle v = reserveVehicle(order);
            double price = calculatePrice(v);
            System.out.println("Vehicle reserved: " + v.getRegistrationNumber());
            System.out.println("Total price: $" + price);
        } else {
            System.out.println("No available vehicle matches your criteria.");
        }
    }
}