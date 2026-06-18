package Entity;
import Entity.Enum.RecoveryStatus;
import Entity.state.vendingMachineState;
public class RecoveryFailure {
    int id;
    int vendingMachineId;
    vendingMachineState state;
    int transactionId;
    RecoveryStatus status;  //pending, failed, successful
     //createdAt
     //completedAt
    RecoveryFailure(int id,int vendingMachineId,vendingMachineState state,int transactionId,RecoveryStatus status){
        this.id=id;
        this.vendingMachineId=vendingMachineId;
        this.state=state;
        this.transactionId=transactionId;
        this.status=status;
    }

}
