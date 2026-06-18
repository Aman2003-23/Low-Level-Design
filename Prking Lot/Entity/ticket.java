package Entity;

import java.sql.Timestamp;
import java.util.UUID;

public class ticket {
  private  UUID ticket_id;
     private Timestamp created_at;
     private Vehicle.VehicleType vehicle_type;
     private UUID spot_id;
   
     private boolean isExpired;
        public ticket(Vehicle.VehicleType vehicle_type,UUID spot_id){
            this.ticket_id=UUID.randomUUID();
           
             this.created_at=new Timestamp(System.currentTimeMillis());
            this.vehicle_type=vehicle_type;
            this.spot_id=spot_id;
            isExpired=false;
        }


        public Timestamp getCreated_at() {
            return created_at;
        }
        public UUID getTicket_id() {
            return ticket_id;
        }

        public UUID getSpot_id() {
            return spot_id;
        }

        public Vehicle.VehicleType getVehicle_type() {
            return vehicle_type;
        }
        public boolean isExpired() {
            return isExpired;
        }
        

}
