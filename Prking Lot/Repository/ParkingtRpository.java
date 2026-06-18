package Repository;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import Entity.Parking_spot;
import Entity.Vehicle;

public class ParkingtRpository {
    private static ParkingtRpository instance = new ParkingtRpository();
    Map<UUID,Parking_spot> parking_spots=new ConcurrentHashMap<>();

    private ParkingtRpository() {}
    
    public static ParkingtRpository getInstance() {
        return instance;
    }

    public void save(Parking_spot spot){
        parking_spots.put(spot.getSpot_id(), spot);
    }

    public UUID findbyId(UUID spot_id){
        return parking_spots.get(spot_id).getSpot_id();
    }
    public void freeSpotById(UUID spot_id){
        if(parking_spots.containsKey(spot_id)){
            parking_spots.get(spot_id).setIs_available(true);
        }
    }

    public List<Parking_spot> findAll(Vehicle.VehicleType spot_type){
         return parking_spots.values().stream()
         .filter(Parking_spot -> Parking_spot.getSpot_type()==spot_type && Parking_spot.isIs_available())
         .collect(Collectors.toList());
    }

    public Parking_spot allocateSlot(Vehicle.VehicleType spot_type){
      return parking_spots.values().stream().filter(spot -> spot.getSpot_type()==spot_type && spot.isIs_available())
       .peek(spot ->spot.setOccupied(true))
       .findFirst().orElse(null);
       
    }
    
}
