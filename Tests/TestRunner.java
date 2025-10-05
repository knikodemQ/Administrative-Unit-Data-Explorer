/**
 * Test runner for all administrative unit tests
 * Runs all test classes and provides summary report
 */
public class TestRunner {
    
    private static int totalTestClasses = 0;
    private static int passedTestClasses = 0;
    
    public static void main(String[] args) {
        System.out.println("Administrative Unit System Test Suite");
        System.out.println("Running comprehensive tests organized by functionality...");
        System.out.println();
        
        // Run all test classes
        runTestClass("BasicFunctionalityTest", BasicFunctionalityTest::main);
        runTestClass("CSVReadingTest", CSVReadingTest::main);
        runTestClass("SearchAndFilterTest", SearchAndFilterTest::main);
        runTestClass("NeighborDetectionTest", NeighborDetectionTest::main);
        runTestClass("SortingTest", SortingTest::main);
        runTestClass("DesignPatternTest", DesignPatternTest::main);
        runTestClass("EdgeCaseTest", EdgeCaseTest::main);
        
        // Print final summary
        printFinalSummary();
    }
    
    private static void runTestClass(String className, TestClassRunner runner) {
        totalTestClasses++;
        System.out.println("Running " + className + "...");
        System.out.println();
        
        try {
            runner.run(new String[0]);
            passedTestClasses++;
            System.out.println(className + " completed successfully.");
        } catch (Exception e) {
            System.out.println(className + " failed with exception: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    private static void printFinalSummary() {
        System.out.println("Overall Test Results");
        
        if (passedTestClasses == totalTestClasses) {
            System.out.println("All " + totalTestClasses + " test classes passed!");
            System.out.println("Your Administrative Unit System is working.");
        } else {
            System.out.println("Test Class Summary:");
            System.out.println("Passed: " + passedTestClasses + "/" + totalTestClasses);
            System.out.println("Success Rate: " + 
                             String.format("%.1f%%", (100.0 * passedTestClasses / totalTestClasses)));
            
            if (passedTestClasses >= totalTestClasses * 0.8) {
                System.out.println("Code quality: Good");
            } else if (passedTestClasses >= totalTestClasses * 0.6) {
                System.out.println("Code quality: Fair");
            } else {
                System.out.println("Code quality: Needs improvement");
            }
        }
        
    }
    
    @FunctionalInterface
    private interface TestClassRunner {
        void run(String[] args) throws Exception;
    }
}