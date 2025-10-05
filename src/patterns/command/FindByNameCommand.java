package patterns.command;

import model.AdminUnitList;

public class FindByNameCommand implements AdminUnitCommand {
    private String searchTerm;
    
    public FindByNameCommand(String searchTerm) {
        this.searchTerm = searchTerm;
    }
    
    @Override
    public void execute(AdminUnitList unitList) {
        System.out.println("Searching for places with '" + searchTerm + "'...");
        AdminUnitList results = unitList.selectByName(searchTerm, false);
        
        if (results.units.isEmpty()) {
            System.out.println("No places found with that name.");
        } else {
            System.out.println("Found " + results.units.size() + " places!");
            results.units.stream()
                .limit(5)
                .forEach(unit -> System.out.println("      - " + unit.name));
            
            if (results.units.size() > 5) {
                System.out.println("... and " + (results.units.size() - 5) + " more!");
            }
        }
    }
    
    @Override
    public String getDescription() {
        return "Find places by name: " + searchTerm;
    }
}