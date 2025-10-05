import java.io.*;
import model.*;
import patterns.strategy.*;
import patterns.command.*;
import patterns.builder.*;

/**
 * Main application 
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to the PL Administrative Data Explorer.");
        System.out.println();
        
        try {
            String currentDir = System.getProperty("user.dir");
            String dataFile = currentDir + "/csv_files/admin-units.csv";
            
            System.out.println("Setting up data loader with progress tracking...");
            AdminUnitListBuilder builder = new AdminUnitListBuilder()
                .withProgressDisplay(true)
                .withMissingValueCalculation(true)
                .withDefaultSorting(new NameSortingStrategy());
            
            AdminUnitList adminUnits = builder.buildFromFile(dataFile);
            
            System.out.println();
            System.out.println("Results, options, and demonstrations:");
            System.out.println();

            // Statistics
            showQuickStats(adminUnits);
            
            // Sorting strategies
            demonstrateSorting(adminUnits);

            // Command Pattern
            demonstrateCommands(adminUnits);
            
            // Filtering 
            demonstrateFiltering(adminUnits);
            
            // Save
            saveResults(adminUnits);
            
            System.out.println();
            System.out.println("All done!");
            
        } catch (Exception e) {
            System.out.println("Something unexpected happened:");
            System.out.println("   " + e.getMessage());
            System.out.println();
            System.out.println("This usually means there's a problem with the data file.");
            System.out.println("Make sure 'csv_files/admin-units.csv' exists and is readable.");
        }
    }
    
    private static void showQuickStats(AdminUnitList units) {
        System.out.println("Quick Statistics:");
        System.out.println("Total units: " + units.units.size());
        
        // Count different administrative levels
        int cities = 0, communes = 0, other = 0;
        for (AdminUnit unit : units.units) {
            if (unit.adminLevel == 8) cities++;
            else if (unit.adminLevel == 7) communes++;
            else other++;
        }
        
        System.out.println("   Cities (level 8): " + cities);
        System.out.println("   Communes (level 7): " + communes);
        System.out.println("   Other levels: " + other);
        System.out.println();
    }
    
    private static void demonstrateSorting(AdminUnitList units) {
        System.out.println("Try different sorting methods.");
        
        java.util.List<SortingStrategy<AdminUnit>> strategies = java.util.Arrays.asList(
            new PopulationSortingStrategy(),
            new AreaSortingStrategy()
        );
        
        for (SortingStrategy<AdminUnit> strategy : strategies) {
            System.out.println("Now " + strategy.getDescription() + "...");
            strategy.sort(units);

            System.out.println("Top result: " + units.units.get(0).name);
        }
        
        // Back to name sorting for consistency
        new NameSortingStrategy().sort(units);
        System.out.println();
    }
    
    private static void demonstrateCommands(AdminUnitList units) {
        System.out.println("Using Command Pattern for operations...");
        CommandExecutor executor = new CommandExecutor(units);
        
        executor.executeCommand(new FindByNameCommand("Kraków"));
        executor.executeCommand(new FindNeighborsCommand("Nowy Targ"));
        
        System.out.println();
    }
    
    private static void demonstrateFiltering(AdminUnitList units) {
        System.out.println("Looking for some specific places...");
        
        // Look for Kraków
        AdminUnitList krakowResults = units.selectByName("Kraków", false);
        if (krakowResults.units.size() > 0) {
            System.out.println("Found " + krakowResults.units.size() + " places with 'Kraków' in the name.");
            System.out.println("For example: " + krakowResults.units.get(0).name);
        } else {
            System.out.println("No places with 'Kraków' found.");
        }
        
        // Look for Warsaw
        AdminUnitList warsawResults = units.selectByName("Warszaw", false);
        if (warsawResults.units.size() > 0) {
            System.out.println("Found " + warsawResults.units.size() + " places with 'Warszaw' in the name!");
        }
        
        System.out.println();
    }
    
    private static void saveResults(AdminUnitList units) {
        System.out.println("Saving a sample to file...");
        
        try (PrintStream fileOut = new PrintStream(new FileOutputStream("Output/sample_output_01.txt"))) {
            fileOut.println("Sample of Administrative Units");
            fileOut.println();
            
            // First 50 units as a sample
            for (int i = 0; i < Math.min(50, units.units.size()); i++) {
                AdminUnit unit = units.units.get(i);
                fileOut.println((i + 1) + ". " + unit.name + 
                              " (level " + unit.adminLevel + 
                              ", area: " + String.format("%.2f", unit.area) + " km²)");
            }

            System.out.println("Sample saved to 'output/sample_output_01.txt'");

        } catch (FileNotFoundException e) {
            System.out.println("Couldn't save to file: " + e.getMessage());
        }
    }
}