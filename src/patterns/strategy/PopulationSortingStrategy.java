package patterns.strategy;

import model.AdminUnit;
import model.AdminUnitList;

/**
 * Sorts units by population (biggest first)
 */
public class PopulationSortingStrategy implements SortingStrategy<AdminUnit> {
    @Override
    public void sort(AdminUnitList unitList) {
        unitList.sortInplaceByPopulation();
        // Reverse to get biggest first
        java.util.Collections.reverse(unitList.units);
    }
    
    @Override
    public String getDescription() {
        return "sorting by population (largest first)";
    }
}