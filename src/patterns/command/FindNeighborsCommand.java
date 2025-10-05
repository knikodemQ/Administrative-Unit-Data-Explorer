package patterns.command;

import model.AdminUnit;
import model.AdminUnitList;

public class FindNeighborsCommand implements AdminUnitCommand {
    private String unitName;
    
    public FindNeighborsCommand(String unitName) {
        this.unitName = unitName;
    }
    
    @Override
    public void execute(AdminUnitList unitList) {
        System.out.println("Looking for neighbors of '" + unitName + "'...");
        
        AdminUnit targetUnit = unitList.units.stream()
            .filter(u -> u.name.toLowerCase().contains(unitName.toLowerCase()))
            .findFirst()
            .orElse(null);
            
        if (targetUnit == null) {
            System.out.println("Sorry, couldn't find a place called '" + unitName + "'");
            return;
        }
        
        System.out.println("Found: " + targetUnit.name);
        AdminUnitList neighbors = unitList.getNeighbors(targetUnit, 10.0);
        
        if (neighbors.units.isEmpty()) {
            System.out.println("No close neighbors found within 10km");
        } else {
            System.out.println("Found " + neighbors.units.size() + " neighbors:");
            neighbors.units.stream()
                .limit(10)
                .forEach(neighbor -> System.out.println("  - " + neighbor.name));
        }
    }
    
    @Override
    public String getDescription() {
        return "Find neighbors of: " + unitName;
    }
}