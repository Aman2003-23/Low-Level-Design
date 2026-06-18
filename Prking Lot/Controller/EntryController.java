package Controller;

import java.security.Timestamp;
import java.util.UUID;

import Entity.Vehicle;
import Entity.ticket;
import Service.ParkingService;
import Service.ticketService;

public class EntryController {
             ParkingService parkingService=new ParkingService();
             ticketService ticketService=new ticketService();

    //car comes in ,parking space assigned, tricket generated
    public ticket Entry(Vehicle.VehicleType vehicle_type){
         //allocate slot
          UUID spot_id=parkingService.allocateSlot(vehicle_type).getSpot_id();
        ticket t=  ticketService.generateTicket(vehicle_type,spot_id);
          return t;


    }
}
