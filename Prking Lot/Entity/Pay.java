package Entity;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

public class Pay {
    UUID payment_id;
    double amunt;
    LocalDateTime created_at;
    public Pay(double amount){
        this.payment_id=UUID.randomUUID();
        this.amunt=amount;
        this.created_at=java.time.LocalDateTime.now();
    }

    public UUID getPayment_id() {
        return payment_id;
    }

    public double getAmunt() {
        return amunt;
    }

    
    
}
