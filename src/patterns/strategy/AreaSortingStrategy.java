package patterns.strategy;

import model.AdminUnit;
import model.AdminUnitList;

/**
 * Sorts units by area (biggest first)
 */
public class AreaSortingStrategy implements SortingStrategy<AdminUnit> {
    @Override
    public void sort(AdminUnitList unitList) {
        unitList.sortInplaceByArea();
        // Reverse to get biggest first
        java.util.Collections.reverse(unitList.units);
    }
    
    @Override
    public String getDescription() {
        return "sorting by area (largest first)";
    }
}