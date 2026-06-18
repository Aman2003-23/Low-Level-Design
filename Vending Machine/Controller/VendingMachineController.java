package Controller;
import Service.VendingMachineService;
import Entity.Product;
import java.util.*;

public class VendingMachineController {
    VendingMachineService vendingMachineService;

    public VendingMachineController(VendingMachineService vendingMachineService){
        this.vendingMachineService=vendingMachineService;
    }
    //list all products
    //customer can select products
    public List<Product> getAllProducts(int machine){
        return vendingMachineService.getAllProducts(machine);

    }
    public Product getProductDetails(int machineId, Product product){
        return vendingMachineService.getProductDetails(machineId,product);
    }
}
