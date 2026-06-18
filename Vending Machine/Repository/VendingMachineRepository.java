package Repository;

import java.util.HashMap;
import java.util.Map;

import Entity.vendingMachine;

public class VendingMachineRepository {
     public Map<Integer,vendingMachine> machines;
     private int machineId;
    public VendingMachineRepository() {
        this.machines = new HashMap<>();
        this.machineId = 1;
    }

    public vendingMachine findByid(int machineId) {
        if(machines.containsKey(machineId)){
            return machines.get(machineId);
        }
        return null;
    }

	public void save(vendingMachine machine) {
		machines.put(machine.getId(),machine);
	}

    
}
