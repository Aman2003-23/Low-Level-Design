package Service;

import Entity.PaymentRequest;
import Entity.Transaction;
import Entity.vendingMachine;
import Repository.PaymentRepository;
import Repository.VendingMachineRepository;

public class PaymentService {
  public  VendingMachineRepository vendingMachineRepository;
    public PaymentRepository paymentRepository;
    public PaymentService(VendingMachineRepository vendingMachineRepository,PaymentRepository paymentRepository){
        this.vendingMachineRepository=vendingMachineRepository;
        this.paymentRepository=paymentRepository;
    }

    public Transaction processPayment(int machineId,PaymentRequest request) {
      vendingMachine machine=  vendingMachineRepository.findByid(machineId);
      if(machine==null){
          System.out.println("machine not found");
          return null;
      } 
      //process payment through machine's state to handkle state management
      Transaction transaction=machine.processPayment(request);
      if(transaction!=null){
          paymentRepository.save(transaction);
          System.out.println("successfull");
      }else{
            System.out.println("failed");
      }
      return transaction;
    }

    public void cancelPayment(int machineId,int transactionId) {
        vendingMachine machine= vendingMachineRepository.findByid(machineId);
        if(machine==null){
            System.out.println("machine not found");
            return;
        }
        machine.cancelPayment(transactionId);
        Transaction transaction=paymentRepository.findById(transactionId);
        System.out.println("successfull");
    }

    
    
}
