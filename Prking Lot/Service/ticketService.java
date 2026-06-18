package Service;

import java.util.UUID;

import Entity.Vehicle;
import Entity.ticket;
import Repository.ticketRepository;

public class ticketService {
    static ticketRepository tr = ticketRepository.getInstance();
    public ticket generateTicket(Vehicle.VehicleType vehicle_Type,UUID spot_id){
        ticket t=new ticket(vehicle_Type,spot_id);
        tr.save(t);
        System.out.println("Generating ticket for vehicle type: "+vehicle_Type+" with spot id: "+spot_id);
        return t;
    }
    public static boolean validateTicket(UUID ticket_id){
        ticket t=tr.getById(ticket_id);
        if(t==null || t.isExpired()){
            return false;
        }
        return true;
    }
}
