package Controller;

import Entity.vendingMachine;
import Service.RecoveryService;

public class RecoveryController {
    //recover() - >recover on the bvasis of state of the vencingachine 
    //processPayment -> return the cashg

    //dispensing ->dispense the product  + cash
    //machine return to idle state
    RecoveryService recoveryService;
    public RecoveryController(RecoveryService recoveryService){
        this.recoveryService=recoveryService;
    }
    public void recover(vendingMachine machine){

    }
}
