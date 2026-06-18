package Entity;
import Entity.Enum.Denomination;

import java.util.HashMap;
import java.util.Map;
public class cashBox {
    int id;
    int vendingMachineId;
    Map<Denomination,Integer> count;
    double amount;
    cashBox(int id,int vendingMachineId){
        this.id=id;
        this.vendingMachineId=vendingMachineId;
        this.count=new HashMap<>();
        this.amount=0.0;
    }
    public void addDenomination(Denomination denomination, int quantity) {
        count.put(denomination, count.getOrDefault(denomination, 0) + quantity);
        amount += denomination.getValue() * quantity;
    }
    public boolean removeDenomination(Denomination denomination, int count2) {
         if(count.containsKey(denomination) && count.get(denomination)>0){
               count.put(denomination,count.get(denomination)-1);
               if(count.get(denomination)==0){
                count.remove(denomination);
               }
               System.out.println("successfully returned change");
               return true;
         }else{
            System.out.println("Failed to return change of "+ denomination.name() + " as it is not available in machine "+vendingMachineId);
            return false;
         }
    }
    public double getTotalAmount(){
        return amount;
    }
}
