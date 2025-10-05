import model.*;

/**
 * Basic functionality tests for administrative units
 * Tests core data loading and validation features
 */
public class BasicFunctionalityTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("Basic Functionality");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: List contains data
        if (runTest("list contains administrative units", BasicFunctionalityTest::testListIsNotEmpty) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Units have required fields
        if (runTest("administrative units have required fields", BasicFunctionalityTest::testUnitsHaveRequiredFields) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Administrative levels are valid
        if (runTest("administrative levels follow Polish structure", BasicFunctionalityTest::testAdministrativeLevelsAreValid) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Geographic data exists
        if (runTest("geographic bounding boxes are present", BasicFunctionalityTest::testGeographicDataExists) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("Basic Functionality", passedTests, totalTests);
    }
    
    private static void testListIsNotEmpty() {
        assertThat(testData.units != null, "Unit list should not be null");
        assertThat(testData.units.size() > 0, "Should have at least one administrative unit");
        assertThat(testData.units.size() > 10000, "Should have substantial amount of data (>10k units)");
    }
    
    private static void testUnitsHaveRequiredFields() {
        // Test first 100 units for performance
        for (int i = 0; i < Math.min(100, testData.units.size()); i++) {
            AdminUnit unit = testData.units.get(i);
            
            assertThat(unit.name != null && !unit.name.trim().isEmpty(), 
                      "Unit at index " + i + " should have non-empty name");
            assertThat(unit.adminLevel >= 1 && unit.adminLevel <= 15, 
                      "Unit " + unit.name + " should have valid admin level (1-15)");
        }
    }
    
    private static void testAdministrativeLevelsAreValid() {
        // Count units by admin level
        int[] levelCounts = new int[16]; // 0-15
        
        for (AdminUnit unit : testData.units) {
            if (unit.adminLevel >= 0 && unit.adminLevel <= 15) {
                levelCounts[unit.adminLevel]++;
            }
        }
        
        // Check that we have expected levels for Polish administrative structure
        assertThat(levelCounts[4] > 0, "Should have voivodeships (level 4)");
        assertThat(levelCounts[7] > 0, "Should have communes (level 7)");
        assertThat(levelCounts[8] > 0, "Should have cities/towns (level 8)");
        
        // Verify we don't have too many different levels
        int levelsWithData = 0;
        for (int count : levelCounts) {
            if (count > 0) levelsWithData++;
        }
        assertThat(levelsWithData <= 10, "Should not have more than 10 different admin levels");
    }
    
    private static void testGeographicDataExists() {
        int unitsWithBoundingBox = 0;
        int unitsWithArea = 0;
        
        // Check first 1000 units for performance
        for (int i = 0; i < Math.min(1000, testData.units.size()); i++) {
            AdminUnit unit = testData.units.get(i);
            
            if (unit.bbox != null) {
                unitsWithBoundingBox++;
                
                // Verify bounding box makes sense
                assertThat(unit.bbox.xmin <= unit.bbox.xmax, 
                          "Unit " + unit.name + " should have valid x coordinates");
                assertThat(unit.bbox.ymin <= unit.bbox.ymax, 
                          "Unit " + unit.name + " should have valid y coordinates");
            }
            
            if (unit.area > 0) {
                unitsWithArea++;
                assertThat(unit.area < 1000000, 
                          "Unit " + unit.name + " area seems unreasonably large: " + unit.area);
            }
        }
        
        assertThat(unitsWithBoundingBox > 0, "Should have some units with bounding boxes");
        assertThat(unitsWithArea > 0, "Should have some units with area data");
    }
}