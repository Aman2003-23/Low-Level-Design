package Service;

import Entity.Price;
import Entity.ticket;

public class PriceService {
    Repository.PricingRpository PricingRpository = new Repository.PricingRpository();
    Repository.ticketRepository ticketRepository = new Repository.ticketRepository();
     public double calculatePrice(int ticket_id){
         
         // java.time.Duration duration = java.time.Duration.between(ticket.getEntryTime(), java.time.LocalDateTime.now());
         //if durations  < 1 then hours=1 else hours = duration

         ticket t=ticketRepository.getById(ticket_id);
         Price price = PricingRpository.findByVehicleType(t.vehicle_type);  //returns the price rule rule of this vehicleType
         //calculate the number of hours
         double rate = price.getRate_per_hour();
        
           java.time.Duration duration = java.time.Duration.between(
               t.created_at.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
               java.time.LocalDateTime.now());
           long hours = duration.toHours();
           if(hours < 1){
                   hours =1;
           }

           return  hours*rate;
    }
}
