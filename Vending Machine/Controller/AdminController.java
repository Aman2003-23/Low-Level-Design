package Controller;

import Entity.Product;
import Entity.vendingMachine;
import Repository.VendingMachineRepository;
import Service.AdminService;
import Service.VendingMachineService;

public class AdminController {
    AdminService adminService;
    VendingMachineService vendingMachineService;
    VendingMachineRepository vendingMachineRepository;
   
  public AdminController(AdminService adminService,VendingMachineService vendingMachineService, VendingMachineRepository vendingMachinerRepository ){
        this.adminService=adminService;
        this.vendingMachineService=vendingMachineService;
        this.vendingMachineRepository=vendingMachinerRepository;
    }
    //validate admin
    //add products ,collect cash`   
    public void addProducts(vendingMachine machine,Product product,int quantity){
        machine.addProduct(product,quantity);
    }
}
