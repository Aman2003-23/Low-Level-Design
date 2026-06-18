package Entity;

import Entity.Enum.ProductType;

public class Product {
    int id;
    ProductType category;
    double price;
   
   public Product(int id,double price,ProductType categorY){
        this.id=id;
        
        this.price=price;
    }

   public String getName() {
       return category.name();
   }
   public int getId() {
       return id;
   }
}
