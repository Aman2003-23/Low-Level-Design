package Entity.state;
import Entity.PaymentRequest;
import Entity.Transaction;
import Entity.vendingMachine;
public interface VendingMachineState {
     public Transaction processPayment(vendingMachine machine,PaymentRequest request);
     public void cancelPayment(vendingMachine machine,int transactionId);
     public String getStateName();
}
