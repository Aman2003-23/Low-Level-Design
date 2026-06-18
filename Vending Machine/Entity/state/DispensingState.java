package Entity.state;

import Entity.PaymentRequest;
import Entity.Transaction;
import Entity.vendingMachine;

public class DispensingState implements VendingMachineState{
    @Override
    public Transaction processPayment(vendingMachine machine, PaymentRequest request) {
        System.out.println("Payment is processed. Please wait.");
        return machine.getCurrentTransaction();
    }

    @Override
    public void cancelPayment(vendingMachine machine, int transactionId) {
        System.out.println("Cannot cancel payment. Dispensing in progress.");
    }

    @Override
    public String getStateName() {
        return "Dispensing State";
    }
    
}
