package task1.order;

import task1.vehicle.VehicleType;

import java.util.Map;

public class Order {
    private VehicleType type;
    private Map<String, Object> desiredFeatures;

    public Order(VehicleType type, Map<String, Object> desiredFeatures) {
        this.type = type;
        this.desiredFeatures = desiredFeatures;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public Map<String, Object> getDesiredFeatures() {
        return desiredFeatures;
    }

    public void setDesiredFeatures(Map<String, Object> desiredFeatures) {
        this.desiredFeatures = desiredFeatures;
    }
}
