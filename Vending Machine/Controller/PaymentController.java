package Controller;

import Entity.PaymentRequest;
import Entity.Transaction;
import Service.PaymentService;

public class PaymentController {
    PaymentService paymentService;
   public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    //cuistomer opts to pay
    //calculate total amount
    //validate inventory if the reqd stock is there
    //processPay
    //update inventory
    //dspnnse product
    public Transaction processPayment(int machineId,PaymentRequest request){
        return paymentService.processPayment(machineId,request);
    }

    public void CancelPayment(int machineId ,int transactionId){
        paymentService.cancelPayment(machineId,transactionId);
    }
    
    

    
}
