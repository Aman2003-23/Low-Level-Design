package Entity.state;

import Entity.PaymentRequest;
import Entity.Transaction;
import Entity.vendingMachine;

public class MaintenanceState implements VendingMachineState{

    @Override
    public Transaction processPayment(vendingMachine machine, PaymentRequest request) {
        System.out.println("Machine is under maintenance. Payment cannot be processed.");
        return null;
    }

    @Override
    public void cancelPayment(vendingMachine machine, int transactionId) {
        System.out.println("Machine is under maintenance. No transactions to cancel.");
    }

    @Override
    public String getStateName() {
        return "Maintenance State";
    }
    
}
