package Entity;

import java.util.Map;
import Entity.Enum.Denomination;
public class PaymentRequest {
    int id;
    private int productId;
    private int quantity;
    private Map<Denomination,Integer> denominations;
    double amount;
    int vendingMachineId;
   public PaymentRequest(int productid,int quatity,Map<Denomination,Integer> denomination){
        this.productId=productid;
        this.quantity=quatity;
        this.denominations=denomination;
       
      
    }
  public int getProductId() {
        return productId;
    }
    public int getQuantity() {
        return quantity;
    }
    public Map<Denomination,Integer> getDenominations() {
        return denominations;
    }
    public double getAmount() {
       
        return 10.0;
    }
}
