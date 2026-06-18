package Repository;

import java.util.HashMap;
import java.util.Map;
import Entity.Product;
public class ProductRepository {
    Map<Product,Integer> mp;
    public ProductRepository(){
        mp=new HashMap<>();
        System.out.println("created produyct repo");
    }

    public void  saveProduct(Product product, int quantity){
        mp.put(product,quantity);
    }
}
