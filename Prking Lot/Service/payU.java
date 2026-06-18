package Service;

import java.util.UUID;
import Repository.PaymentReposotory;

public class payU implements Payment{ 
    Repository.PaymentReposotory paymentReposotory = Repository.PaymentReposotory.getInstance();
    @Override
    public boolean makePayment(double amount, UUID ticket_id) {
        System.out.println("Payment of amount: "+amount+" made for ticket id: "+ticket_id);
       paymentReposotory.save(ticket_id, amount);  
        return true;
    }

    public void payInCash(double amount, UUID ticket_id) {
        System.out.println("Payment of amount: "+amount+" made in cash");
         paymentReposotory.save(ticket_id, amount);  
    }
}