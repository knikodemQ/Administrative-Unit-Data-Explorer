import model.*;
import data.*;
import patterns.strategy.*;
import patterns.command.*;
import patterns.builder.*;

/**
 * Design pattern implementation tests
 * Tests Factory, Builder, Strategy, Observer, and Command patterns
 */
public class DesignPatternTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("Design Patterns");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: Builder Pattern
        if (runTest("builder pattern creates AdminUnitList correctly", DesignPatternTest::testBuilderPattern) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Strategy Pattern
        if (runTest("strategy pattern works with different sorting strategies", DesignPatternTest::testStrategyPattern) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Command Pattern
        if (runTest("command pattern executes commands correctly", DesignPatternTest::testCommandPattern) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Factory Pattern
        if (runTest("factory pattern creates different CSV readers", DesignPatternTest::testFactoryPattern) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 5: Builder Configuration
        if (runTest("builder handles different configurations", DesignPatternTest::testBuilderConfigurations) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("Design Patterns", passedTests, totalTests);
    }
    
    private static void testBuilderPattern() {
        try {
            AdminUnitList builtList = new AdminUnitListBuilder()
                .withProgressDisplay(false)
                .buildFromFile("csv_files/admin-units.csv");
            
            assertThat(builtList != null, "Builder should return non-null list");
            assertThat(builtList.units.size() > 0, "Built list should contain units");
            assertThat(builtList.units.size() == testData.units.size(), 
                      "Built list should have same size as direct read");
                      
        } catch (Exception e) {
            throw new AssertionError("Builder pattern should work without exceptions: " + e.getMessage());
        }
    }
    
    private static void testStrategyPattern() {
        // Create test list with a few units
        AdminUnitList testList = new AdminUnitList();
        for (int i = 0; i < Math.min(20, testData.units.size()); i++) {
            testList.units.add(testData.units.get(i));
        }
        
        // Test all sorting strategies work
        try {
            java.util.List<SortingStrategy<AdminUnit>> strategies = java.util.Arrays.asList(
                new NameSortingStrategy(),
                new PopulationSortingStrategy(),
                new AreaSortingStrategy()
            );
            
            for (SortingStrategy<AdminUnit> strategy : strategies) {
                assertThat(strategy.getDescription() != null, 
                          "Strategy should have non-null description");
                assertThat(!strategy.getDescription().trim().isEmpty(), 
                          "Strategy should have non-empty description");
                
                // Test sorting doesn't throw exception
                strategy.sort(testList);
                
                assertThat(testList.units.size() > 0, 
                          "List should not be empty after sorting with " + strategy.getClass().getSimpleName());
            }
            
        } catch (Exception e) {
            throw new AssertionError("Strategy pattern should work without exceptions: " + e.getMessage());
        }
    }
    
    private static void testCommandPattern() {
        try {
            CommandExecutor executor = new CommandExecutor(testData);
            
            // Test individual commands
            FindByNameCommand findCommand = new FindByNameCommand("Kraków");
            StatisticsCommand statsCommand = new StatisticsCommand();
            
            assertThat(findCommand.getDescription() != null && !findCommand.getDescription().isEmpty(), 
                      "FindByNameCommand should have description");
            assertThat(statsCommand.getDescription() != null && !statsCommand.getDescription().isEmpty(), 
                      "StatisticsCommand should have description");
            
            // Test command execution doesn't throw exceptions
            executor.executeCommand(findCommand);
            executor.executeCommand(statsCommand);
            
        } catch (Exception e) {
            throw new AssertionError("Command pattern should work without exceptions: " + e.getMessage());
        }
    }
    
    private static void testFactoryPattern() {
        try {
            // Test factory creates different types of readers
            CSVReader standardReader = CSVReaderFactory.createAdminUnitReader("csv_files/admin-units.csv");
            CSVReader customReader = CSVReaderFactory.createCustomReader("csv_files/admin-units.csv", ";", true);
            
            assertThat(standardReader != null, "Factory should create standard reader");
            assertThat(customReader != null, "Factory should create custom reader");
            
            // Readers should be different instances
            assertThat(standardReader != customReader, "Factory should create different instances");
            
        } catch (Exception e) {
            throw new AssertionError("Factory pattern should work without exceptions: " + e.getMessage());
        }
    }
    
    private static void testBuilderConfigurations() {
        try {
            // Test different builder configurations
            AdminUnitListBuilder builder1 = new AdminUnitListBuilder()
                .withProgressDisplay(false)
                .withMissingValueCalculation(true);
                
            AdminUnitListBuilder builder2 = new AdminUnitListBuilder()
                .withProgressDisplay(false)
                .withHierarchy(false);
                
            AdminUnitListBuilder builder3 = new AdminUnitListBuilder()
                .withProgressDisplay(false)
                .withDefaultSorting(new NameSortingStrategy());
            
            // Test that all configurations work
            AdminUnitList list1 = builder1.buildFromFile("csv_files/admin-units.csv");
            AdminUnitList list2 = builder2.buildFromFile("csv_files/admin-units.csv");  
            AdminUnitList list3 = builder3.buildFromFile("csv_files/admin-units.csv");
            
            assertThat(list1.units.size() > 0, "Builder config 1 should work");
            assertThat(list2.units.size() > 0, "Builder config 2 should work");
            assertThat(list3.units.size() > 0, "Builder config 3 should work");
            
            // All should load same amount of data
            assertThat(list1.units.size() == list2.units.size(), 
                      "Different configurations should load same amount of data");
            assertThat(list2.units.size() == list3.units.size(), 
                      "Different configurations should load same amount of data");
            
        } catch (Exception e) {
            throw new AssertionError("Builder configurations should work without exceptions: " + e.getMessage());
        }
    }
}