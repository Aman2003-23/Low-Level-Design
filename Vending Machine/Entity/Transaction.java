package Entity;
import Entity.Enum.TransactionStatus;
public class Transaction {
    int id;
   
    int VendingMachineId;
    int productId;
    private TransactionStatus status;
    double inserted;
    double required;
    double retruned;
   public Transaction(int id,int VendingMachineId,int productId,double required){
        this.id=id;
      
        this.VendingMachineId=VendingMachineId;
        this.productId=productId;
        this.inserted=0.0;
        this.retruned=0.0;
        this.status=TransactionStatus.PENDING;
        this.required=required;
    }
    public int getById() {
        return id;
    }
    public TransactionStatus getStatus() {
        return status;
    }

    public int getProductId(){
        return productId;
    }
    public int getVendingMachineId(){
        return VendingMachineId;
    }
    public void addPayment(double amountInserted) {
        this.inserted=amountInserted;
    }
    public double getAmountInserted() {
        return inserted;
    }
    public void cancel() {
        System.out.println("Transaction canceled, amount refunded: " + inserted);
       
    }

}
