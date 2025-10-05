package patterns.command;

import model.AdminUnit;
import model.AdminUnitList;

public class StatisticsCommand implements AdminUnitCommand {
    @Override
    public void execute(AdminUnitList unitList) {
        System.out.println("Gathering statistics...");
        
        long cities = unitList.units.stream().filter(u -> u.adminLevel == 8).count();
        long communes = unitList.units.stream().filter(u -> u.adminLevel == 7).count();
        long voivodeships = unitList.units.stream().filter(u -> u.adminLevel == 4).count();
        
        System.out.println("Total administrative units: " + unitList.units.size());
        System.out.println("Cities and towns (level 8): " + cities);
        System.out.println("Communes (level 7): " + communes);
        System.out.println("Voivodeships (level 4): " + voivodeships);
        
        // Find largest by area
        AdminUnit largestByArea = unitList.units.stream()
            .filter(u -> u.area > 0)
            .max((a, b) -> Double.compare(a.area, b.area))
            .orElse(null);
            
        if (largestByArea != null) {
            System.out.println("Largest by area: " + largestByArea.name + 
                             " (" + String.format("%.2f", largestByArea.area) + " km?)");
        }
        
        // Find most populous
        AdminUnit mostPopulous = unitList.units.stream()
            .filter(u -> u.population > 0)
            .max((a, b) -> Double.compare(a.population, b.population))
            .orElse(null);
            
        if (mostPopulous != null) {
            System.out.println("Most populous: " + mostPopulous.name + 
                             " (" + String.format("%.0f", mostPopulous.population) + " people)");
        }
    }
    
    @Override
    public String getDescription() {
        return "Display comprehensive statistics";
    }
}