package Service;

import java.util.ArrayList;
import java.util.List;

import Entity.Product;
import Entity.Enum.ProductType;
import Repository.VendingMachineRepository;

public class VendingMachineService {
    VendingMachineRepository vendingMachineRepository;
    public VendingMachineService(VendingMachineRepository vendingMachineRepository){
        this.vendingMachineRepository=vendingMachineRepository;
    }
    public List<Product> getAllProducts(int machine){
        System.out.println("returning all products");
        List<Product> products=new ArrayList<>();
        products.add(new Product(0,ProductType.SNACKS,10.00));
        products.add(new Product(1,ProductType.SNACKS,10.00));
        products.add(new Product(2,ProductType.SNACKS,10.00));

        return products;
        }
    public Product getProductDetails(int machineId, Product product) {
          //we can find the product from the repo based on product and then return details about it
          return new Product(0,ProductType.SNACKS,10.00);
    }
        
    }
