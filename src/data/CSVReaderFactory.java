package data;

/**
 * Pattern for creating different types of CSV readers
 * depending on the file format and requirements.
 */
public class CSVReaderFactory {
    
    /**
     * Creates a CSV reader for standard administrative unit files.
     * @param filename path to the CSV file
     * @return configured CSV reader
     */
    public static CSVReader createAdminUnitReader(String filename) {
        try {
            return new CSVReader(filename, ",", true);
        } catch (Exception e) {
            System.out.println("Couldn't open the file: " + filename);
            System.out.println("Make sure the file exists and you have permission to read it.");
            return null;
        }
    }
    
    /**
     * Creates a CSV reader with custom settings.
     * @param filename path to the CSV file
     * @param delimiter field separator (like "," or ";")
     * @param hasHeaders whether the first row contains column names
     * @return configured CSV reader
     */
    public static CSVReader createCustomReader(String filename, String delimiter, boolean hasHeaders) {
        try {
            return new CSVReader(filename, delimiter, hasHeaders);
        } catch (Exception e) {
            System.out.println("There's a problem with the file: " + filename);
            System.out.println("Error details: " + e.getMessage());
            return null;
        }
    }
}