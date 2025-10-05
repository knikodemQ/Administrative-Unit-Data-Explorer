import model.*;

/**
 * Base class for all administrative unit tests
 * Provides common test utilities and setup functionality
 */
public abstract class BaseTest {
    
    protected static AdminUnitList testData;
    protected static boolean dataLoaded = false;
    
    /**
     * Load test data if not already loaded
     */
    protected static void setupTestData() {
        if (!dataLoaded) {
            System.out.println("Loading test data...");
            try {
                testData = new AdminUnitList();
                testData.read("csv_files/admin-units.csv");
                dataLoaded = true;
                System.out.println("Test data loaded: " + testData.units.size() + " units");
            } catch (Exception e) {
                System.out.println("Failed to load test data: " + e.getMessage());
                System.exit(1);
            }
        }
    }
    
    /**
     * Run a single test with proper error handling
     */
    protected static TestResult runTest(String testName, TestRunnable test) {
        System.out.print("  Testing " + testName + "... ");
        
        try {
            test.run();
            System.out.println("PASS");
            return TestResult.PASS;
        } catch (AssertionError e) {
            System.out.println("FAIL");
            System.out.println("Assertion: " + e.getMessage());
            return TestResult.FAIL;
        } catch (Exception e) {
            System.out.println("ERROR");
            System.out.println("Exception: " + e.getMessage());
            return TestResult.ERROR;
        }
    }
    
    /**
     * Assert that a condition is true
     */
    protected static void assertThat(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
    
    /**
     * Print test category header
     */
    protected static void printTestHeader(String category) {
        System.out.println(category + " Tests");
        System.out.println("--" + "-".repeat(category.length()) + "------");
    }
    
    /**
     * Print test results summary
     */
    protected static void printTestSummary(String category, int passed, int total) {
        System.out.println();
        System.out.println(category + " Results: " + passed + "/" + total + " passed");
        
        if (passed == total) {
            System.out.println("All tests passed!");
        } else {
            System.out.println("Some tests failed. Review output above.");
        }
        System.out.println();
    }
    
    /**
     * Functional interface for test methods
     */
    @FunctionalInterface
    protected interface TestRunnable {
        void run() throws Exception;
    }
    
    /**
     * Test result enumeration
     */
    protected enum TestResult {
        PASS, FAIL, ERROR
    }
}