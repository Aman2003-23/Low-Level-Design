package Service;

import java.util.UUID;

import Entity.Parking_spot;
import Entity.Vehicle;
import Repository.ParkingtRpository;
import Repository.ticketRepository;

public class ParkingService {
   Repository.ticketRepository ticketRepository = Repository.ticketRepository.getInstance();
    Repository.ParkingtRpository parkingtRpository = Repository.ParkingtRpository.getInstance();
     public Parking_spot allocateSlot(Vehicle.VehicleType vehicle_type){
        //check for the parking spot of this type and allocate it
        System.out.println("Allocating parking spot for vehicle type: "+vehicle_type);
        Parking_spot spot= parkingtRpository.allocateSlot(vehicle_type);
        if(spot!=null){
            return spot;
        } 
        return null;
     }

     public void freeSpot(UUID tickte_id){
      UUID spot_id=ticketRepository.getById(tickte_id).getSpot_id();
        parkingtRpository.freeSpotById(spot_id);
     }
}
