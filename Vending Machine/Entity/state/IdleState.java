package Entity.state;

import java.util.Map;

import javax.swing.text.html.parser.Entity;

import Entity.PaymentRequest;
import Entity.Product;
import Entity.Transaction;
import Entity.vendingMachine;
import Entity.Enum.Denomination;
import Entity.state.DispensingState;

public class IdleState implements VendingMachineState{

    
    @Override
    public Transaction processPayment(vendingMachine machine, PaymentRequest request) {
        System.out.println("  payment to be processed here in idle state");

        //TODO -validate stock and if suifficient change is avilable in the machine before creating transaction
        
   //create transaction\
   Transaction transaction =new Transaction(0,machine.getId(),request.getProductId(),request.getAmount());
   machine.setCurrentTransaction(transaction);

   double amountInserted = request.getAmount();
   transaction.addPayment(amountInserted);
    
   //add cash to machine
    for (Map.Entry<Denomination, Integer> entry : request.getDenominations().entrySet()) {
            machine.addCash(entry.getKey(), entry.getValue());
        }

        machine.setState(new ProcessPaymentState());
        try {
            Thread.sleep(1000); // Simulate payment processing time
            machine.setState(new DispensingState());
            
            // Dispense the product
            Product product = machine.getInventory().keySet().stream()
                .filter(p -> p.getId() == request.getProductId())
                .findFirst()
                .orElse(null);
            
            if (product != null) {
                machine.dispenseProduct(product);
                // Change state back to IdleState after dispensing
                machine.setState(new IdleState());
            }
            
        } catch (InterruptedException e) {
            System.out.println("IdleState: Payment processing interrupted");
            machine.setState(new IdleState());
        }
        
        System.out.println("IdleState: Payment processed, transaction created: " + transaction.getById());
        return transaction;
    }

    @Override
    public void cancelPayment(vendingMachine machine, int transactionId) {
        System.out.println("  payment can be  canceled here in idle state");
    }

    @Override
    public String getStateName() {
        return "Idle";
    }

    
}
