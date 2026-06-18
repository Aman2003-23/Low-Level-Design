package Entity;

public class Inventory {
    int id;
    int productId;
    Product product;
    int minThreshold;
    Inventory(int id,int productId,Product product,int minThreshold){
        this.id=id;
        this.productId=productId;
        this.product=product;
        this.minThreshold=minThreshold;
    }
}
