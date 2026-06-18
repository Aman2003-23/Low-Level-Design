package Entity;
import java.util.HashMap;
import java.util.Map;

import Entity.Enum.Denomination;
import Entity.state.IdleState;
import Entity.state.VendingMachineState;
 public class vendingMachine{
    int id;
    boolean operational;
   private  VendingMachineState state;
    private Transaction currentTransaction;
    private Map<Product,Integer> inventory;
    private cashBox cashBox;
    public vendingMachine(int id){
        this.id=id;
        this.operational=true;
        this.state=new IdleState();
        this.inventory=new HashMap<>();
        this.cashBox=new cashBox(1,id);
    }
    public VendingMachineState getState(){
        return this.state;
    }
    public void setState(VendingMachineState state){
        this.state=state;
    }

    public Transaction processPayment(PaymentRequest request){
        this.state.processPayment(this,request);
        return this.currentTransaction;
    }

    public void cancelPayment(int transactionId){
        this.state.cancelPayment(this,transactionId);
    }

    public void addProduct(Product product,int quantity){
        inventory.put(product, inventory.getOrDefault(product, 0)+quantity);
        System.out.println("Added "+quantity+" of "+ " to machine "+id);
    }

    public void addCash(Denomination denomination,int quantity){
        cashBox.addDenomination(denomination, quantity);
    }

    public boolean hasProduct(Product product){
        return inventory.containsKey(product) && inventory.get(product)>0;
    }

    public void dispenseProduct(Product product){
       if(hasProduct(product)){
        inventory.put(product,inventory.get(product)-1);
        if(inventory.get(product)==0){
            inventory.remove(product);
        }
       }else{
        System.out.println("cannot dispense product "+product.getName()+" as it is out of stock in machine "+id);
       }
    }

    public void removeCash(Denomination denomination, int count){
         boolean success=cashBox.removeDenomination(denomination,count);
         if(success){
            System.out.println("Removed "+count+" of "+ denomination.name() + " from machine "+id);
         }else{
            System.out.println("Failed to remove "+count+" of "+ denomination.name() + " from machine "+id);
        }
    }
    public void setCurrentTransaction(Transaction transaction) {
         this.currentTransaction=transaction;
    }
    public int getId() {
        return id;
    }
    public Map getInventory() {
        return inventory;
    }
    public Transaction getCurrentTransaction() {
        return currentTransaction;
    }
    public boolean isOperational() {
       return operational==true;
    }
 }