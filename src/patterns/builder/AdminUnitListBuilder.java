package patterns.builder;

import model.*;
import patterns.strategy.SortingStrategy;

/**
 * Builder pattern for creating AdminUnitList with various configuration options.
 * This makes the creation process more flexible and readable.
 */
public class AdminUnitListBuilder {
    private boolean shouldCalculateMissingValues = true;
    private boolean shouldBuildHierarchy = true;
    private boolean shouldShowProgress = false;
    private SortingStrategy<AdminUnit> defaultSorting = null;
    
    /**
     * Set whether to automatically calculate missing population/density values
     */
    public AdminUnitListBuilder withMissingValueCalculation(boolean calculate) {
        this.shouldCalculateMissingValues = calculate;
        return this;
    }
    
    /**
     * Set whether to build parent-child relationships
     */
    public AdminUnitListBuilder withHierarchy(boolean buildHierarchy) {
        this.shouldBuildHierarchy = buildHierarchy;
        return this;
    }
    
    /**
     * Set whether to show progress during loading
     */
    public AdminUnitListBuilder withProgressDisplay(boolean showProgress) {
        this.shouldShowProgress = showProgress;
        return this;
    }
    
    /**
     * Set default sorting strategy to apply after loading
     */
    public AdminUnitListBuilder withDefaultSorting(SortingStrategy<AdminUnit> sorting) {
        this.defaultSorting = sorting;
        return this;
    }
    
    /**
     * Builds the AdminUnitList and load data from file
     */
    public AdminUnitList buildFromFile(String filename) {
        if (shouldShowProgress) {
            System.out.println("Starting to load data from: " + filename);
        }
        
        AdminUnitList list = new AdminUnitList();
        
        try {
            if (shouldShowProgress) {
                System.out.println("Reading CSV file...");
            }
            
            list.read(filename);
            
            if (shouldShowProgress) {
                System.out.println("Loaded " + list.units.size() + " administrative units");
            }
            
            if (shouldCalculateMissingValues) {
                if (shouldShowProgress) {
                    System.out.println("Calculating missing values...");
                }
            }
            
            if (shouldBuildHierarchy) {
                if (shouldShowProgress) {
                    System.out.println("Building administrative hierarchy...");
                }
                buildParentChildRelationships(list);
            }
            
            if (defaultSorting != null) {
                if (shouldShowProgress) {
                    System.out.println("Applying default sorting: " + defaultSorting.getDescription());
                }
                defaultSorting.sort(list);
            }
            
            if (shouldShowProgress) {
                System.out.println("All done, your data is ready to use.");
            }
            
        } catch (Exception e) {
            System.out.println("Something went wrong while loading the data:");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please check if the file exists and is readable.");
        }
        
        return list;
    }
    
    /**
     * Creates an empty AdminUnitList without loading data
     */
    public AdminUnitList build() {
        return new AdminUnitList();
    }
    
    /**
     * This creates a proper hierarchy based on administrative levels
     */
    private void buildParentChildRelationships(AdminUnitList list) {
        // Clear existing relationships
        for (AdminUnit unit : list.units) {
            unit.children.clear();
        }
        
        for (AdminUnit potential_child : list.units) {
            AdminUnit bestParent = null;
            double smallestArea = Double.MAX_VALUE;
            
            for (AdminUnit potential_parent : list.units) {
                // Parent must have lower admin level (higher in hierarchy)
                if (potential_parent.adminLevel >= potential_child.adminLevel) {
                    continue;
                }
                // Child must be contained within parent's bounding box
                if (potential_parent.bbox != null && potential_child.bbox != null) {
                    if (potential_parent.bbox.contains(potential_child.bbox)) {
                        if (potential_parent.area < smallestArea && potential_parent.area > 0) {
                            bestParent = potential_parent;
                            smallestArea = potential_parent.area;
                        }
                    }
                }
            }
            
            // Assigns parent-child relationship
            if (bestParent != null) {
                potential_child.parent = bestParent;
                bestParent.children.add(potential_child);
            }
        }
    }
}