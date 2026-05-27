package Entity;

public class Parking_spot {
    int spot_id;
    String spot_type;
    boolean is_available;
    Parking_spot(int spot_id,String spot_type,boolean is_available){
        this.spot_id=spot_id;
        this.spot_type=spot_type;
        this.is_available=is_available;
    }

   
}
