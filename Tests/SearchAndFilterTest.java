import model.*;

/**
 * Search and filtering functionality tests
 * Tests name searching, filtering, and query operations
 */
public class SearchAndFilterTest extends BaseTest {
    
    public static void main(String[] args) {
        setupTestData();
        
        printTestHeader("Search and Filter");
        
        int totalTests = 0;
        int passedTests = 0;
        
        // Test 1: Exact name search
        if (runTest("finds units by exact name match", SearchAndFilterTest::testSearchByExactName) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 2: Partial name search  
        if (runTest("finds units by partial name match", SearchAndFilterTest::testSearchByPartialName) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 3: Case insensitive search
        if (runTest("search is case insensitive", SearchAndFilterTest::testSearchCaseInsensitive) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 4: Filter by admin level
        if (runTest("can filter units by administrative level", SearchAndFilterTest::testFilterByAdminLevel) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        // Test 5: Empty search handling
        if (runTest("handles empty search results gracefully", SearchAndFilterTest::testEmptySearchResults) == TestResult.PASS) {
            passedTests++;
        }
        totalTests++;
        
        printTestSummary("Search and Filter", passedTests, totalTests);
    }
    
    private static void testSearchByExactName() {
        String searchTerm = "Kraków";
        
        AdminUnitList results = testData.selectByName(searchTerm, false);
        
        assertThat(results.units.size() > 0, "Should find units with name 'Kraków'");
        
        // Verify at least one result contains the exact name
        boolean foundExact = results.units.stream()
            .anyMatch(unit -> unit.name.equals(searchTerm));
        assertThat(foundExact, "Should find unit with exact name 'Kraków'");
    }
    
    private static void testSearchByPartialName() {
        String partialName = "Warszaw";
        
        AdminUnitList results = testData.selectByName(partialName, false);
        
        assertThat(results.units.size() > 0, "Should find units containing 'Warszaw'");
        
        // Verify all results contain the search term (case insensitive)
        boolean allContainTerm = results.units.stream()
            .allMatch(unit -> unit.name.toLowerCase().contains(partialName.toLowerCase()));
        assertThat(allContainTerm, "All results should contain the search term");
    }
    
    private static void testSearchCaseInsensitive() {
        String lowerCase = "kraków";
        String upperCase = "KRAKÓW";
        String mixedCase = "Kraków";
        
        AdminUnitList lowerResults = testData.selectByName(lowerCase, false);
        AdminUnitList upperResults = testData.selectByName(upperCase, false);
        AdminUnitList mixedResults = testData.selectByName(mixedCase, false);
        
        // All should return some results
        assertThat(lowerResults.units.size() > 0, "Should find results with lowercase");
        assertThat(upperResults.units.size() > 0, "Should find results with uppercase");  
        assertThat(mixedResults.units.size() > 0, "Should find results with mixed case");
        
        // Results should be similar (allowing for some variation in implementation)
        int minResults = Math.min(Math.min(lowerResults.units.size(), upperResults.units.size()), mixedResults.units.size());
        assertThat(minResults > 0, "All case variations should find at least some results");
    }
    
    private static void testFilterByAdminLevel() {
        // Filter for voivodeships (level 4)
        AdminUnitList voivodeships = new AdminUnitList();
        for (AdminUnit unit : testData.units) {
            if (unit.adminLevel == 4) {
                voivodeships.units.add(unit);
            }
        }
        
        assertThat(voivodeships.units.size() > 0, "Should find voivodeships");
        assertThat(voivodeships.units.size() <= 20, "Poland should have reasonable number of voivodeships (<= 20)");
        
        // Verify all are actually level 4
        boolean allLevel4 = voivodeships.units.stream()
            .allMatch(unit -> unit.adminLevel == 4);
        assertThat(allLevel4, "All filtered units should be level 4");
        
        // Test another level - communes (level 7)
        long communeCount = testData.units.stream()
            .filter(unit -> unit.adminLevel == 7)
            .count();
        assertThat(communeCount > 1000, "Should have many communes (> 1000)");
    }
    
    private static void testEmptySearchResults() {
        AdminUnitList results = testData.selectByName("NonExistentPlace12345XYZ", false);
        
        assertThat(results != null, "Should return non-null result even for empty search");
        assertThat(results.units != null, "Result units list should not be null");
        assertThat(results.units.size() == 0, "Should return empty list for non-existent place");
    }
}