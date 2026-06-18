import java.util.HashMap;
import java.util.Map;

import Controller.PaymentController;
import Controller.RecoveryController;
import Controller.VendingMachineController;
import Entity.PaymentRequest;
import Entity.Product;
import Entity.Transaction;
import Entity.vendingMachine;
import Entity.Enum.Denomination;
import Entity.Enum.ProductType;
import Repository.AdminRepository;
import Repository.PaymentRepository;
import Repository.ProductRepository;
import Repository.RecoveryRepository;
import Repository.VendingMachineRepository;
import Service.AdminService;
import Service.PaymentService;
import Service.RecoveryService;
import Service.VendingMachineService;


public class Application {
    public static void main(String args[]){
         VendingMachineRepository vendingMachineRepository=new VendingMachineRepository();
         PaymentRepository paymentRepository=new PaymentRepository(null);
        RecoveryRepository recoveryRepositort=new RecoveryRepository();
        AdminRepository adminRepository=new AdminRepository();
        ProductRepository productRepository=new ProductRepository();


       VendingMachineService vendingMachineService=new VendingMachineService(vendingMachineRepository);
       PaymentService paymentService=new PaymentService(vendingMachineRepository, paymentRepository);
       RecoveryService recoveryService=new RecoveryService();
       AdminService adminService=new AdminService();

       VendingMachineController vendingMachineController =new VendingMachineController(vendingMachineService);
       PaymentController paymentController=new PaymentController(paymentService);
       RecoveryController recoveryCopntroller=new RecoveryController(recoveryService);
      

       //entity
       System.out.println("creating vending machine");
       vendingMachine machine=new vendingMachine(0);
       vendingMachineRepository.save(machine);

       //creqate and add some products to the inventory
       Product cola = new Product(1, 2.50, ProductType.SNACKS);
        Product chips = new Product(2, 1.50, ProductType.BEVERAGES);
        Product chocolate = new Product(3, 1.00, ProductType.CANDY);
        Product water = new Product(4,  1.00, ProductType.SNACKS);
        Product cookies = new Product(5,  2.00, ProductType.BEVERAGES);

        productRepository.saveProduct(cookies, 1);
        productRepository.saveProduct(cola , 5);
        productRepository.saveProduct(water, 3);
        productRepository.saveProduct(chips, 2);
        productRepository.saveProduct(chocolate, 1);
        

        machine.addProduct(cookies,1);
        machine.addProduct(water,5);
        machine.addProduct(chips,3);
        machine.addProduct(chocolate,5);
        machine.addProduct(cola,5);


         Map<Denomination,Integer> payment=new HashMap<>();
         payment.put(Denomination.FIVE,1);
        //products added to cart and now make paytment
        PaymentRequest paymentRequest=new PaymentRequest(1,1,payment);

        Transaction transaction=paymentController.processPayment(0, paymentRequest);
        if(transaction!=null){
            System.out.println("payment successfuk");
            System.out.println(transaction.getById());
            System.out.println(transaction.getAmountInserted());
            System.out.println(transaction.getProductId());
        }

        //display macine state

        System.out.println(machine.getState());
        System.out.println(machine.isOperational());

        //wait for ransaction to be completed
        System.out.println("procesing payment");
        try{
            Thread.sleep(1000);
            System.out.println("payment successful");
        }catch(InterruptedException e){
            System.out.println("some unexpected error occurred,m please try again later!");
        }

        //display cashbOX statsu
        System.out.println("cash box");
       
     }
}
