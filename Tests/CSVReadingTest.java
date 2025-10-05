import model.*;


/**
 * CSV reading functionality tests
 * Tests file loading, parsing, and error handling
 */
public class CSVReadingTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("CSV Reading");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: Valid file processing
        if (runTest("processes valid CSV file correctly", CSVReadingTest::testCSVReaderHandlesValidFile) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Invalid file handling
        if (runTest("handles non-existent file gracefully", CSVReadingTest::testCSVReaderHandlesInvalidFile) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Offset and limit functionality
        if (runTest("offset and limit work correctly", CSVReadingTest::testOffsetAndLimitFunctionality) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Data consistency
        if (runTest("data loading is consistent", CSVReadingTest::testDataConsistency) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("CSV Reading", passedTests, totalTests);
    }
    
    private static void testCSVReaderHandlesValidFile() {
        AdminUnitList newList = new AdminUnitList();
        
        try {
            newList.read("csv_files/admin-units.csv");
            
            assertThat(newList.units.size() > 0, "Should successfully read units from CSV");
            assertThat(newList.units.size() == testData.units.size(), 
                      "Should read same number of units consistently");
                      
            // Verify first unit has expected structure
            AdminUnit firstUnit = newList.units.get(0);
            assertThat(firstUnit.name != null && !firstUnit.name.isEmpty(), 
                      "First unit should have a name");
        } catch (Exception e) {
            throw new RuntimeException("Should not throw exception for valid file: " + e.getMessage());
        }
    }
    
    private static void testCSVReaderHandlesInvalidFile() {
        AdminUnitList newList = new AdminUnitList();
        boolean exceptionCaught = false;
        
        try {
            newList.read("non_existent_file.csv");
        } catch (Exception e) {
            exceptionCaught = true;
            // This is expected behavior
        }
        
        // Either exception should be thrown OR list should remain empty
        boolean handledProperly = exceptionCaught || newList.units.size() == 0;
        assertThat(handledProperly, "Should handle non-existent file by throwing exception or keeping list empty");
    }
    
    private static void testOffsetAndLimitFunctionality() {
        int offset = 100;
        int limit = 50;
        
        AdminUnitList limited = testData.selectByName("", false, offset, limit);
        
        assertThat(limited.units.size() <= limit, 
                  "Result should not exceed limit of " + limit);
        assertThat(limited.units.size() >= 0, 
                  "Should return non-negative number of results");
        
        // Test with different offset to ensure it works
        AdminUnitList withoutOffset = testData.selectByName("", false, 0, limit);
        
        if (limited.units.size() > 0 && withoutOffset.units.size() > 0) {
            // If both have results, they should be different due to offset
            boolean differentResults = !limited.units.get(0).name.equals(withoutOffset.units.get(0).name);
            assertThat(differentResults || offset >= testData.units.size(), 
                      "Offset should produce different results (unless offset is too large)");
        }
    }
    
    private static void testDataConsistency() {
        // Load data multiple times and verify consistency
        AdminUnitList list1 = new AdminUnitList();
        AdminUnitList list2 = new AdminUnitList();
        
        try {
            list1.read("csv_files/admin-units.csv");
            list2.read("csv_files/admin-units.csv");
            
            assertThat(list1.units.size() == list2.units.size(), 
                      "Multiple loads should produce same number of units");
            
            // Check first few units are identical
            int checkCount = Math.min(10, list1.units.size());
            for (int i = 0; i < checkCount; i++) {
                AdminUnit unit1 = list1.units.get(i);
                AdminUnit unit2 = list2.units.get(i);
                
                assertThat(unit1.name.equals(unit2.name), 
                          "Unit " + i + " should have same name in both loads");
                assertThat(unit1.adminLevel == unit2.adminLevel, 
                          "Unit " + i + " should have same admin level in both loads");
            }
        } catch (Exception e) {
            throw new RuntimeException("Should not throw exception for consistency test: " + e.getMessage());
        }
    }
}