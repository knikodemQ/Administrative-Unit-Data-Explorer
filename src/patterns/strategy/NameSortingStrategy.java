package patterns.strategy;

import model.AdminUnit;
import model.AdminUnitList;

/**
 * Sorts units by name alphabetically
 */
public class NameSortingStrategy implements SortingStrategy<AdminUnit> {
    @Override
    public void sort(AdminUnitList unitList) {
        unitList.sortInplaceByName();
    }
    
    @Override
    public String getDescription() {
        return "sorting by name (A to Z)";
    }
}