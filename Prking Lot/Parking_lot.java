import Entity.*;
import Service.*;
import Repository.*;
import Controller.*;
import java.util.*;

public class Parking_lot {
    public static void main(String args[]){
           // Get singleton repository instances
           ParkingtRpository parkingRepo = ParkingtRpository.getInstance();
           PricingRpository pricingRepo = PricingRpository.getInstance();
           ticketRepository ticketRepo = ticketRepository.getInstance();
           
           System.out.println("========== PARKING LOT SYSTEM TEST ==========\n");
           
           // Step 1: Initialize parking spots (5 CAR spots, 3 BIKE spots, 2 TRUCK spots)
           System.out.println("--- Step 1: Initializing Parking Spots ---");
           initializeParkingSpots(parkingRepo);
           System.out.println("✓ Parking spots initialized\n");
           
           // Step 2: Initialize pricing rules
           System.out.println("--- Step 2: Initializing Pricing Rules ---");
           initializePricingRules(pricingRepo);
           System.out.println("✓ Pricing rules initialized\n");
           
           // Step 3: Test Entry for Vehicle 1 (CAR)
           System.out.println("--- Step 3: Vehicle Entry Test ---");
           EntryController entryController = new EntryController();
           
           Vehicle vehicle1 = new Vehicle("ABC123", Vehicle.VehicleType.CAR);
           System.out.println("Vehicle 1 entering: " + vehicle1.getVehicle_number() + 
                              " (Type: " + vehicle1.getVehicleType() + ")");
           
           ticket ticket1 = entryController.Entry(Vehicle.VehicleType.CAR);
           System.out.println("✓ Ticket Generated - ID: " + ticket1.getTicket_id() + 
                              ", Spot ID: " + ticket1.getSpot_id() + "\n");
           
           // Step 4: Test Entry for Vehicle 2 (BIKE)
           Vehicle vehicle2 = new Vehicle("XYZ789", Vehicle.VehicleType.BIKE);
           System.out.println("Vehicle 2 entering: " + vehicle2.getVehicle_number() + 
                              " (Type: " + vehicle2.getVehicleType() + ")");
           
           ticket ticket2 = entryController.Entry(Vehicle.VehicleType.BIKE);
           System.out.println("✓ Ticket Generated - ID: " + ticket2.getTicket_id() + 
                              ", Spot ID: " + ticket2.getSpot_id() + "\n");
           
           // Step 5: Test Entry for Vehicle 3 (TRUCK)
           Vehicle vehicle3 = new Vehicle("TRK456", Vehicle.VehicleType.TRUCK);
           System.out.println("Vehicle 3 entering: " + vehicle3.getVehicle_number() + 
                              " (Type: " + vehicle3.getVehicleType() + ")");
           
           ticket ticket3 = entryController.Entry(Vehicle.VehicleType.TRUCK);
           System.out.println("✓ Ticket Generated - ID: " + ticket3.getTicket_id() + 
                              ", Spot ID: " + ticket3.getSpot_id() + "\n");
           
           // Step 6: Simulate parking duration (wait to show time difference)
           System.out.println("--- Step 4: Simulating Parking Duration ---");
           System.out.println("Vehicles parked. Waiting 2 seconds to simulate parking duration...\n");
           try {
               Thread.sleep(2000); // Sleep for 2 seconds
           } catch (InterruptedException e) {
               e.printStackTrace();
           }
           
           // Step 7: Test Exit for Vehicle 1 (CAR)
           System.out.println("--- Step 5: Vehicle Exit Test ---");
           ExitController exitController = new ExitController();
           
           System.out.println("Vehicle 1 exiting (Ticket: " + ticket1.getTicket_id() + ")");
           exitController.Exit(ticket1.getTicket_id());
           System.out.println();
           
           // Step 8: Test Exit for Vehicle 2 (BIKE)
           System.out.println("Vehicle 2 exiting (Ticket: " + ticket2.getTicket_id() + ")");
           exitController.Exit(ticket2.getTicket_id());
           System.out.println();
           
           // Step 9: Test Exit for Vehicle 3 (TRUCK)
           System.out.println("Vehicle 3 exiting (Ticket: " + ticket3.getTicket_id() + ")");
           exitController.Exit(ticket3.getTicket_id());
           System.out.println();
           
           // Step 10: Test Re-entry after exit
           System.out.println("--- Step 6: Testing Re-entry After Exit ---");
           Vehicle vehicle4 = new Vehicle("DEF987", Vehicle.VehicleType.CAR);
           System.out.println("Vehicle 4 entering: " + vehicle4.getVehicle_number() + 
                              " (Type: " + vehicle4.getVehicleType() + ")");
           
           ticket ticket4 = entryController.Entry(Vehicle.VehicleType.CAR);
           System.out.println("✓ Ticket Generated - ID: " + ticket4.getTicket_id() + 
                              ", Spot ID: " + ticket4.getSpot_id() + "\n");
           
           System.out.println("========== TEST COMPLETED SUCCESSFULLY ==========");
    }
    
    private static void initializeParkingSpots(ParkingtRpository repo) {
        // Create 5 CAR parking spots
        for (int i = 1; i <= 5; i++) {
            Parking_spot spot = new Parking_spot(Vehicle.VehicleType.CAR, 1);
            repo.save(spot);
            System.out.println("  Created CAR spot - " + spot.getSpot_id());
        }
        
        // Create 3 BIKE parking spots
        for (int i = 1; i <= 3; i++) {
            Parking_spot spot = new Parking_spot(Vehicle.VehicleType.BIKE, 2);
            repo.save(spot);
            System.out.println("  Created BIKE spot - " + spot.getSpot_id());
        }
        
        // Create 2 TRUCK parking spots
        for (int i = 1; i <= 2; i++) {
            Parking_spot spot = new Parking_spot(Vehicle.VehicleType.TRUCK, 3);
            repo.save(spot);
            System.out.println("  Created TRUCK spot - " + spot.getSpot_id());
        }
    }
    
    private static void initializePricingRules(PricingRpository repo) {
        // Set rates: CAR = 50/hour, BIKE = 30/hour, TRUCK = 100/hour
        Price carPrice = new Price(Vehicle.VehicleType.CAR, 50.0);
        Price bikePrice = new Price(Vehicle.VehicleType.BIKE, 30.0);
        Price truckPrice = new Price(Vehicle.VehicleType.TRUCK, 100.0);
        
        repo.save(carPrice);
        System.out.println("  CAR rate: ₹50/hour");
        
        repo.save(bikePrice);
        System.out.println("  BIKE rate: ₹30/hour");
        
        repo.save(truckPrice);
        System.out.println("  TRUCK rate: ₹100/hour");
    }
}
