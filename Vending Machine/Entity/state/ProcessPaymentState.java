package Entity.state;

import Entity.PaymentRequest;
import Entity.Transaction;
import Entity.vendingMachine;

public class ProcessPaymentState implements VendingMachineState{
    @Override
    public Transaction processPayment(vendingMachine machine,PaymentRequest request) {
        System.out.println("cannot new payment in this state");
        //process payment and update inventory
        //if payment successful then change state to idle else failed
        return null;
    }

    @Override
    public void cancelPayment(vendingMachine machine, int transactionId) {
        System.out.println("can cancel payment now in ProcessPaymentState");
       Transaction transaction=machine.getCurrentTransaction();
       if(transaction!=null && transaction.getById()==transactionId){
        double amountToBeRefund= transaction.getAmountInserted();
        transaction.cancel();
        machine.setCurrentTransaction(null);
        machine.setState(new IdleState());
        System.out.println("payment canceled and amount refunded: "+amountToBeRefund);
       }else{
        System.out.println("no transaction found with id: "+transactionId);
       }
    }

    @Override
    public String getStateName() {
        return "ProcessPaymentState";
    }
    
}
