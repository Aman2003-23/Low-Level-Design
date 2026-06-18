package Controller;

import java.util.UUID;

import Service.ParkingService;
import Service.Payment;
import Service.payU;
import Service.PriceService;
import Service.ticketService;

public class ExitController {
    ticketService ticketService = new ticketService();
    PriceService priceService = new PriceService();
    Payment payment = new  payU();
    ParkingService parkingService = new ParkingService();

    public void Exit(UUID ticket_id){
       boolean status= ticketService.validateTicket(ticket_id);
       if(status){
        double price= priceService.calculatePrice(ticket_id);
        boolean Paystatus = payment.makePayment(price,ticket_id);
        if(Paystatus){
            parkingService.freeSpot(ticket_id);
            return;
        }
        else{
        payment.payInCash(price,ticket_id);
         parkingService.freeSpot(ticket_id);
        }
    }    else{
        System.out.println("Invalid ticket");
    }
}
}
