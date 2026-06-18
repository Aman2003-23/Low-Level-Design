package Entity;

import java.util.UUID;

public class Price {
    UUID id;
    double rate_per_hour;
    Vehicle.VehicleType vehicle_Type;
    public Price(Vehicle.VehicleType vehicle_Type,double rate_per_hour){
        this.id=UUID.randomUUID();
        this.vehicle_Type=vehicle_Type;
        this.rate_per_hour=rate_per_hour;
    }

    public UUID getId() {
        return id;
    }
    public Vehicle.VehicleType getVehicle_Type() {
        return vehicle_Type;
    }

    public  double getRate_per_hour() {
        return rate_per_hour;
    }
}
