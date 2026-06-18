package Repository;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentReposotory{
    private static PaymentReposotory instance = new PaymentReposotory();
    Map<UUID, Double> paymentMap=new ConcurrentHashMap<>();
    
    private PaymentReposotory() {}
    
    public static PaymentReposotory getInstance() {
        return instance;
    }
    
    public void save(UUID ticket_id, double amount){
        paymentMap.put(ticket_id, amount);
    }
}