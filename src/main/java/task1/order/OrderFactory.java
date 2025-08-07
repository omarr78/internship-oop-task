package task1.order;

import task1.vehicle.*;

import java.util.Map;

public class OrderFactory {

    public static Order createOrder(VehicleTypes vehicleTypes,Map<String, Object> features){
        VehicleType vehicleType;
        vehicleType = switch(vehicleTypes) {
            case CAR -> new Car();
            case TRUCK -> new Truck();
            case MOTORCYCLE -> new Motorcycle();
        };
        return new Order(vehicleType, features);
    }
}
