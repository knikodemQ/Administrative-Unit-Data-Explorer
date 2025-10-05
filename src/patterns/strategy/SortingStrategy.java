package patterns.strategy;

import model.AdminUnitList;

public interface SortingStrategy<T> {
    void sort(AdminUnitList unitList);
    String getDescription();
}