package Controller;

import Service.ParkingService;
import Service.Payment;
import Service.payU;
import Service.PriceService;
import Service.ticketService;

public class ExitController {
    ticketService ticketservice =new ticketService();
    PriceService priceService = new PriceService();
    payU payService = new payU();
    ParkingService parkingService = new ParkingService();

    public void Exit(int ticket_id){
       boolean status= ticketService.validateTicket(ticket_id);
        double price= priceService.calculatePrice(ticket_id);
        boolean Paystatus = Payment.makePayment(price,ticket_id);
        if(Paystatus){
            parkingService.freeSpot(ticket_id);
            return;
        }
        else{
        Payment.payInCash(price);
         parkingService.freeSpot(ticket_id);
        }
    }
}
