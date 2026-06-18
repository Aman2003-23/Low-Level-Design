package Repository;

import java.util.HashMap;
import java.util.Map;

import Entity.Transaction;

public class PaymentRepository {
    public Map<Integer,Transaction> transactionMap;
    public PaymentRepository(Map<Integer,Transaction> transactionMap){
        this.transactionMap=new HashMap<>();
    }
   

    public void save(Transaction transaction) {
           transactionMap.put(transaction.getById(), transaction);
    }

    public Transaction findById(int transactionId) {
        return transactionMap.get(transactionId);
    }
    
}
    
    
    

