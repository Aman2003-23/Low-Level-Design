package Repository;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import Entity.Price;
import Entity.Vehicle;

public class PricingRpository {
    private static PricingRpository instance = new PricingRpository();
    Map<UUID,Price> rules=new ConcurrentHashMap<>();
    Map<Vehicle.VehicleType,UUID> vehicle_type_to_rule=new ConcurrentHashMap<>();  

    private PricingRpository() {}
    
    public static PricingRpository getInstance() {
        return instance;
    }

    public Price save(Price price){
      rules.put(price.getId(), price);
      vehicle_type_to_rule.put(price.getVehicle_Type(),price.getId());
      return price;
    }

    public Price findById(UUID ruleId){
      return rules.get(ruleId);
    }

    public Price findByVehicleType(Vehicle.VehicleType vehicleType){
      UUID ruleId= vehicle_type_to_rule.get(vehicleType);  //returns the UUDof the price rule
      return findById(ruleId);
    }

}
