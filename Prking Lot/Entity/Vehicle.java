package Entity;
public class Vehicle {
    String vehicle_number;
    VehicleType vehicleType;

    public enum VehicleType {
        CAR,
        BIKE,
        TRUCK
    }
    public Vehicle(String vehicle_number,VehicleType vehicleType){
        this.vehicle_number=vehicle_number;
        this.vehicleType=vehicleType;
    }
    public String getVehicle_number() {
        return vehicle_number;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }
}