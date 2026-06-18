package Service;

import java.util.UUID;

public interface Payment{
    boolean makePayment(double amount,UUID ticket_id);

    void payInCash(double amount,UUID ticket_id);
}
