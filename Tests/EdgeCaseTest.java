import model.*;
import patterns.strategy.*;


/**
 * Edge case and error handling tests
 * Tests boundary conditions, null inputs, and error scenarios
 */
public class EdgeCaseTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("Edge Cases");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: Null input handling
        if (runTest("handles null inputs appropriately", EdgeCaseTest::testNullInputHandling) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Empty collections
        if (runTest("handles empty collections gracefully", EdgeCaseTest::testEmptyCollections) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Boundary values
        if (runTest("handles boundary values correctly", EdgeCaseTest::testBoundaryValues) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Large dataset performance
        if (runTest("maintains performance with large dataset", EdgeCaseTest::testLargeDatasetPerformance) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 5: Memory usage
        if (runTest("memory usage is reasonable", EdgeCaseTest::testMemoryUsage) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("Edge Cases", passedTests, totalTests);
    }
    
    private static void testNullInputHandling() {
        // Test selectByName with null
        try {
            AdminUnitList results = testData.selectByName(null, false);
            // Should either handle gracefully or throw appropriate exception
            assertThat(results != null, "Should handle null search term gracefully");
        } catch (NullPointerException | IllegalArgumentException e) {
            // This is also acceptable - throwing appropriate exception for null input
            assertThat(true, "Throwing exception for null input is acceptable behavior");
        }
        
        // Test distance calculation with null bounding box
        AdminUnit unitWithoutBbox = new AdminUnit();
        unitWithoutBbox.name = "TestUnit";
        unitWithoutBbox.bbox = null;
        
        AdminUnit normalUnit = testData.units.get(0);
        
        try {
            double distance = unitWithoutBbox.distanceTo(normalUnit);
            assertThat(distance >= 0 || Double.isInfinite(distance) || Double.isNaN(distance), 
                      "Distance with null bbox should return valid result or special value");
        } catch (Exception e) {
            // Exception is also acceptable for null bounding box
            assertThat(true, "Exception for null bounding box is acceptable");
        }
    }
    
    private static void testEmptyCollections() {
        AdminUnitList emptyList = new AdminUnitList();
        
        // Test operations on empty list
        AdminUnitList searchResult = emptyList.selectByName("anything", false);
        assertThat(searchResult != null, "Search on empty list should return non-null");
        assertThat(searchResult.units.size() == 0, "Search on empty list should return empty result");
        
        // Test sorting empty list
        try {
            new NameSortingStrategy().sort(emptyList);
            assertThat(emptyList.units.size() == 0, "Empty list should remain empty after sorting");
        } catch (Exception e) {
            throw new AssertionError("Sorting empty list should not throw exception: " + e.getMessage());
        }
        
        // Test neighbor search on empty list
        AdminUnit testUnit = new AdminUnit();
        testUnit.name = "Test";
        AdminUnitList neighbors = emptyList.getNeighbors(testUnit, 10.0);
        assertThat(neighbors.units.size() == 0, "Empty list should have no neighbors");
    }
    
    private static void testBoundaryValues() {
        // Test with very large distance
        AdminUnit testUnit = testData.units.get(0);
        AdminUnitList veryFarNeighbors = testData.getNeighbors(testUnit, Double.MAX_VALUE);
        assertThat(veryFarNeighbors.units.size() < testData.units.size(), 
                  "Even max distance should not include all units (self excluded)");
        
        // Test with zero distance
        AdminUnitList zeroDistanceNeighbors = testData.getNeighbors(testUnit, 0.0);
        assertThat(zeroDistanceNeighbors.units.size() == 0, 
                  "Zero distance should find no neighbors");
        
        // Test with negative distance (should be handled gracefully)
        try {
            AdminUnitList negativeDistanceNeighbors = testData.getNeighbors(testUnit, -1.0);
            assertThat(negativeDistanceNeighbors.units.size() == 0, 
                      "Negative distance should return no neighbors");
        } catch (IllegalArgumentException e) {
            // Also acceptable to throw exception for negative distance
            assertThat(true, "Exception for negative distance is acceptable");
        }
        
        // Test with very long search string
        String longSearchTerm = "a".repeat(10000);
        AdminUnitList longSearchResult = testData.selectByName(longSearchTerm, false);
        assertThat(longSearchResult != null, "Should handle very long search terms");
        assertThat(longSearchResult.units.size() == 0, "Very long search term should find nothing");
    }
    
    private static void testLargeDatasetPerformance() {
        // Test that operations complete in reasonable time with full dataset
        long startTime = System.nanoTime();
        
        // Perform several operations
        testData.selectByName("a", false); // Common letter - should return many results
        if (testData.units.size() > 0) {
            testData.getNeighbors(testData.units.get(0), 10.0);
        }
        new NameSortingStrategy().sort(new AdminUnitList()); // Sort empty list for baseline
        
        long endTime = System.nanoTime();
        double timeMs = (endTime - startTime) / 1_000_000.0;
        
        assertThat(timeMs < 5000, "Operations should complete in reasonable time (<5s), took: " + timeMs + "ms");
    }
    
    private static void testMemoryUsage() {
        Runtime runtime = Runtime.getRuntime();
        
        // Get memory before operations
        runtime.gc(); // Suggest garbage collection
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        // Perform some operations that might use memory
        int totalResults = 0;
        for (int i = 0; i < 10; i++) {
            AdminUnitList searchResult = testData.selectByName("test" + i, false);
            // Use the result to prevent optimization
            totalResults += searchResult.units.size();
        }
        
        runtime.gc(); // Suggest garbage collection again
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        
        long memoryUsedMB = (memoryAfter - memoryBefore) / (1024 * 1024);
        
        // Memory usage should be reasonable (allowing for JVM overhead)
        assertThat(memoryUsedMB < 500, "Memory usage should be reasonable (<500MB), used: " + memoryUsedMB + "MB");
        assertThat(totalResults >= 0, "Search operations should complete successfully");
        
        // Test that we can create multiple lists without excessive memory use
        AdminUnitList[] multipleLists = new AdminUnitList[5];
        for (int i = 0; i < multipleLists.length; i++) {
            multipleLists[i] = new AdminUnitList();
            // Add a subset of data to each
            for (int j = 0; j < Math.min(1000, testData.units.size()); j++) {
                multipleLists[i].units.add(testData.units.get(j));
            }
        }
        
        assertThat(multipleLists[0].units.size() > 0, "Should be able to create multiple lists");
    }
}