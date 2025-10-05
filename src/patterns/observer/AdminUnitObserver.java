package patterns.observer;

/**
 * Observer pattern for monitoring AdminUnitList operations.
 */
public interface AdminUnitObserver {
    void onUnitsLoaded(int count);
    void onFilterApplied(String filterName, int resultCount);
    void onSortingApplied(String sortType);
}

/**
 * Simple console observer that prints what's happening
 */
class ConsoleObserver implements AdminUnitObserver {
    @Override
    public void onUnitsLoaded(int count) {
        System.out.println("Successfully loaded " + count + " administrative units!");
    }
    
    @Override
    public void onFilterApplied(String filterName, int resultCount) {
        System.out.println("Applied filter '" + filterName + "' - found " + resultCount + " matching units");
    }
    
    @Override
    public void onSortingApplied(String sortType) {
        System.out.println("Data sorted by " + sortType);
    }
}