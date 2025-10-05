import model.*;

/**
 * Neighbor detection functionality tests
 * Tests geographic calculations and neighbor finding algorithms
 */
public class NeighborDetectionTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("Neighbor Detection");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: Basic neighbor detection
        if (runTest("can find basic neighbors", NeighborDetectionTest::testBasicNeighborDetection) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Distance calculations
        if (runTest("distance calculations work correctly", NeighborDetectionTest::testDistanceCalculations) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Performance of neighbor search
        if (runTest("neighbor search has acceptable performance", NeighborDetectionTest::testNeighborSearchPerformance) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Different distance ranges
        if (runTest("different distance ranges work correctly", NeighborDetectionTest::testDifferentDistanceRanges) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 5: Edge cases
        if (runTest("handles edge cases properly", NeighborDetectionTest::testEdgeCases) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("Neighbor Detection", passedTests, totalTests);
    }
    
    private static void testBasicNeighborDetection() {
        // Find a unit with bounding box
        AdminUnit testUnit = null;
        for (AdminUnit unit : testData.units) {
            if (unit.bbox != null) {
                testUnit = unit;
                break;
            }
        }
        
        assertThat(testUnit != null, "Should find at least one unit with bounding box for testing");
        
        AdminUnitList neighbors = testData.getNeighbors(testUnit, 10.0);
        
        assertThat(neighbors != null, "getNeighbors should return non-null result");
        assertThat(neighbors.units != null, "Neighbors list should not be null");
        assertThat(neighbors.units.size() >= 0, "Should return valid number of neighbors");
        assertThat(neighbors.units.size() < testData.units.size(), 
                  "Neighbors should be subset of all units");
    }
    
    private static void testDistanceCalculations() {
        // Find units with bounding boxes for testing
        AdminUnit unit1 = null;
        AdminUnit unit2 = null;
        
        for (AdminUnit unit : testData.units) {
            if (unit.bbox != null) {
                if (unit1 == null) {
                    unit1 = unit;
                } else if (unit2 == null) {
                    unit2 = unit;
                    break;
                }
            }
        }
        
        assertThat(unit1 != null && unit2 != null, 
                  "Should find at least two units with bounding boxes");
        
        // Test distance to self should be 0
        double distanceToSelf = unit1.distanceTo(unit1);
        assertThat(distanceToSelf == 0.0, "Distance to self should be 0");
        
        // Test distance between different units
        double distance = unit1.distanceTo(unit2);
        assertThat(distance >= 0.0, "Distance should be non-negative");
        assertThat(distance < 10000.0, "Distance should be reasonable (< 10000 km)");
        
        // Test symmetry: distance(A,B) should equal distance(B,A)
        double reverseDistance = unit2.distanceTo(unit1);
        double tolerance = 0.001; // Allow small floating point differences
        assertThat(Math.abs(distance - reverseDistance) < tolerance, 
                  "Distance calculation should be symmetric");
    }
    
    private static void testNeighborSearchPerformance() {
        // Pick a unit for performance testing
        AdminUnit testUnit = null;
        for (AdminUnit unit : testData.units) {
            if (unit.bbox != null) {
                testUnit = unit;
                break;
            }
        }
        
        assertThat(testUnit != null, "Need a unit with bounding box for performance test");
        
        long startTime = System.nanoTime();
        AdminUnitList neighbors = testData.getNeighbors(testUnit, 10.0);
        long endTime = System.nanoTime();
        
        double timeMs = (endTime - startTime) / 1_000_000.0;
        
        assertThat(timeMs < 1000, "Neighbor search should complete in reasonable time (< 1000ms), took: " + timeMs + "ms");
        assertThat(neighbors.units.size() >= 0, "Should return valid result set");
    }
    
    private static void testDifferentDistanceRanges() {
        // Find a unit for testing
        AdminUnit testUnit = null;
        for (AdminUnit unit : testData.units) {
            if (unit.bbox != null) {
                testUnit = unit;
                break;
            }
        }
        
        assertThat(testUnit != null, "Need a unit with bounding box for range test");
        
        AdminUnitList closeNeighbors = testData.getNeighbors(testUnit, 5.0);
        AdminUnitList farNeighbors = testData.getNeighbors(testUnit, 20.0);
        
        assertThat(closeNeighbors.units.size() <= farNeighbors.units.size(), 
                  "Larger radius should find same or more neighbors");
        
        // Test very small distance
        AdminUnitList veryCloseNeighbors = testData.getNeighbors(testUnit, 0.1);
        assertThat(veryCloseNeighbors.units.size() <= closeNeighbors.units.size(), 
                  "Very small radius should find fewer or equal neighbors");
    }
    
    private static void testEdgeCases() {
        // Test with unit that has no bounding box
        AdminUnit unitWithoutBbox = new AdminUnit();
        unitWithoutBbox.name = "TestUnit";
        unitWithoutBbox.bbox = null;
        
        AdminUnitList neighborsOfUnitWithoutBbox = testData.getNeighbors(unitWithoutBbox, 10.0);
        assertThat(neighborsOfUnitWithoutBbox != null, 
                  "Should handle unit without bounding box gracefully");
        assertThat(neighborsOfUnitWithoutBbox.units.size() == 0, 
                  "Unit without bounding box should have no neighbors");
        
        // Test with zero distance
        AdminUnit testUnit = null;
        for (AdminUnit unit : testData.units) {
            if (unit.bbox != null) {
                testUnit = unit;
                break;
            }
        }
        
        if (testUnit != null) {
            AdminUnitList zeroDistanceNeighbors = testData.getNeighbors(testUnit, 0.0);
            assertThat(zeroDistanceNeighbors.units.size() == 0, 
                      "Zero distance should find no neighbors (excluding self)");
        }
        
        // Test with very large distance
        if (testUnit != null) {
            AdminUnitList allNeighbors = testData.getNeighbors(testUnit, 50000.0); // 50,000 km
            assertThat(allNeighbors.units.size() < testData.units.size(), 
                      "Even very large distance should not include all units (self excluded)");
        }
    }
}