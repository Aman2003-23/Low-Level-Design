package Entity;
import java.util.*;
class Floor{
     UUID floor_id;
     int floor_no;
     boolean is_Available;
     List<Parking_spot> parking_spots=new ArrayList<>();
     Floor(UUID floor_id,int flor_no){
        this.floor_id=floor_id;
         this.floor_no=floor_no;
        
     }

     public int getFloor_no(){
        return floor_no;
     }

     public UUID floor_id(){
        return floor_id;
     }
}