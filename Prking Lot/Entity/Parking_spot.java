package Entity;

import java.util.UUID;

public class Parking_spot {
    UUID spot_id;
    Vehicle.VehicleType spot_type;
    boolean is_available;
    int floor_no;
    public Parking_spot(Vehicle.VehicleType spot_type,int floor_no){
      this.spot_id=UUID.randomUUID(); 
        this.spot_type=spot_type;
        this.floor_no=floor_no;
        this.is_available=true;
      
    }
   //getters and setters
    public UUID getSpot_id() {
        return spot_id;
    }

    public Vehicle.VehicleType getSpot_type() {
        return spot_type;
    }
    public boolean isIs_available() {
        return is_available;
    }
    public int getFloor_no() {
        return floor_no;
    }

    public void setOccupied(boolean occupied){
        this.is_available = !occupied;
    }
    
    public void setIs_available(boolean is_available) {
        this.is_available = is_available;
    }
    


   
}
