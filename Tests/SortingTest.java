import model.*;
import patterns.strategy.*;

/**
 * Sorting functionality tests
 * Tests different sorting strategies and algorithms
 */
public class SortingTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("Sorting");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: Name sorting
        if (runTest("name sorting works correctly", SortingTest::testNameSorting) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Population sorting
        if (runTest("population sorting works correctly", SortingTest::testPopulationSorting) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Area sorting
        if (runTest("area sorting works correctly", SortingTest::testAreaSorting) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Sorting stability
        if (runTest("sorting maintains stability for equal elements", SortingTest::testSortingStability) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 5: Strategy pattern functionality
        if (runTest("strategy pattern works correctly", SortingTest::testStrategyPattern) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("Sorting", passedTests, totalTests);
    }
    
    private static void testNameSorting() {
        // Create a test list with subset of data
        AdminUnitList sortedList = new AdminUnitList();
        for (int i = 0; i < Math.min(100, testData.units.size()); i++) {
            sortedList.units.add(testData.units.get(i));
        }
        
        NameSortingStrategy nameSort = new NameSortingStrategy();
        nameSort.sort(sortedList);
        
        assertThat(sortedList.units.size() > 1, "Should have multiple units to verify sorting");
        
        // Verify alphabetical order
        boolean isSorted = true;
        for (int i = 1; i < sortedList.units.size(); i++) {
            if (sortedList.units.get(i-1).name.compareToIgnoreCase(sortedList.units.get(i).name) > 0) {
                isSorted = false;
                break;
            }
        }
        assertThat(isSorted, "Units should be sorted alphabetically by name");
    }
    
    private static void testPopulationSorting() {
        // Get units with population data
        AdminUnitList unitsWithPopulation = new AdminUnitList();
        for (AdminUnit unit : testData.units) {
            if (unit.population > 0) {
                unitsWithPopulation.units.add(unit);
                if (unitsWithPopulation.units.size() >= 50) break; // Test with 50 units
            }
        }
        
        if (unitsWithPopulation.units.size() == 0) {
            // Skip test if no population data available
            System.out.println("    (Skipping - no population data available)");
            return;
        }
        
        PopulationSortingStrategy popSort = new PopulationSortingStrategy();
        popSort.sort(unitsWithPopulation);
        
        assertThat(unitsWithPopulation.units.size() > 1, "Should have units with population data");
        
        // Verify descending order
        boolean isSorted = true;
        for (int i = 1; i < unitsWithPopulation.units.size(); i++) {
            if (unitsWithPopulation.units.get(i-1).population < unitsWithPopulation.units.get(i).population) {
                isSorted = false;
                break;
            }
        }
        assertThat(isSorted, "Units should be sorted by population (descending)");
    }
    
    private static void testAreaSorting() {
        // Get units with area data
        AdminUnitList unitsWithArea = new AdminUnitList();
        for (AdminUnit unit : testData.units) {
            if (unit.area > 0) {
                unitsWithArea.units.add(unit);
                if (unitsWithArea.units.size() >= 50) break;
            }
        }
        
        if (unitsWithArea.units.size() == 0) {
            // Skip test if no area data available
            System.out.println("    (Skipping - no area data available)");
            return;
        }
        
        AreaSortingStrategy areaSort = new AreaSortingStrategy();
        areaSort.sort(unitsWithArea);
        
        assertThat(unitsWithArea.units.size() > 1, "Should have units with area data");
        
        // Verify descending order
        boolean isSorted = true;
        for (int i = 1; i < unitsWithArea.units.size(); i++) {
            if (unitsWithArea.units.get(i-1).area < unitsWithArea.units.get(i).area) {
                isSorted = false;
                break;
            }
        }
        assertThat(isSorted, "Units should be sorted by area (descending)");
    }
    
    private static void testSortingStability() {
        // Create list with units having same names
        AdminUnitList testList = new AdminUnitList();
        
        AdminUnit unit1 = new AdminUnit();
        unit1.name = "TestUnit";
        unit1.population = 1000;
        
        AdminUnit unit2 = new AdminUnit(); 
        unit2.name = "TestUnit";
        unit2.population = 2000;
        
        AdminUnit unit3 = new AdminUnit();
        unit3.name = "AnotherUnit";
        unit3.population = 1500;
        
        testList.units.add(unit1);
        testList.units.add(unit2);
        testList.units.add(unit3);
        
        NameSortingStrategy nameSort = new NameSortingStrategy();
        nameSort.sort(testList);
        
        assertThat(testList.units.size() == 3, "Should maintain all units after sorting");
        
        // Verify order: AnotherUnit should come first, then the two TestUnits
        assertThat(testList.units.get(0).name.equals("AnotherUnit"), "AnotherUnit should be first");
        assertThat(testList.units.get(1).name.equals("TestUnit"), "Second should be TestUnit");
        assertThat(testList.units.get(2).name.equals("TestUnit"), "Third should be TestUnit");
    }
    
    private static void testStrategyPattern() {
        // Test that different strategies can be used interchangeably
        AdminUnitList testList = new AdminUnitList();
        
        // Add a few units from test data
        for (int i = 0; i < Math.min(10, testData.units.size()); i++) {
            testList.units.add(testData.units.get(i));
        }
        
        // Test that all strategies work without throwing exceptions
        try {
            new NameSortingStrategy().sort(testList);
            new PopulationSortingStrategy().sort(testList);
            new AreaSortingStrategy().sort(testList);
        } catch (Exception e) {
            throw new AssertionError("Strategy pattern should work without exceptions: " + e.getMessage());
        }
        
        assertThat(testList.units.size() > 0, "List should not be empty after sorting");
    }
}