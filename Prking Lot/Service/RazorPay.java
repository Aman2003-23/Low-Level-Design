package Service;

import java.util.UUID;
import Repository.PaymentReposotory;

public class RazorPay  implements Payment{
    Repository.PaymentReposotory paymentReposotory = Repository.PaymentReposotory.getInstance();
    @Override
    public boolean makePayment(double amount,UUID ticket_id){
        System.out.println("Payment of "+amount+" for ticket id "+ticket_id+" made using RazorPay");
         paymentReposotory.save(ticket_id, amount);  
        return true;
    }

    @Override
    public void payInCash(double amount, UUID ticket_id) {
        System.out.println("not applicable for RazorPay");
         paymentReposotory.save(ticket_id, amount);  
    }
    
}
