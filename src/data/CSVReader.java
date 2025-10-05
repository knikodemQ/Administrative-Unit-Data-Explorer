package data;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CSVReader {
    BufferedReader reader;
    String delimiter;
    boolean hasHeader;

    // column names in file order
    List<String> columnLabels = new ArrayList<>();
    // column name to column index mapping
    Map<String,Integer> columnLabelsToInt = new HashMap<>();

    public CSVReader(Reader reader, String delimiter, boolean hasHeader) throws IOException {
        this.reader = new BufferedReader(reader);
        this.delimiter = delimiter;
        this.hasHeader = hasHeader;
        if (hasHeader) {
            this.parseHeader();
        }
    }

    /**
     * @param filename  - file name
     * @param delimiter - field separator
     * @param hasHeader - whether file has header row
     */

    public CSVReader(String filename, String delimiter, boolean hasHeader) throws IOException {
        this(new FileReader(filename), delimiter, hasHeader);
    }

    public CSVReader(String filename, String delimiter) throws IOException {
        this(filename, delimiter, false);
    }

    public CSVReader(String filename) throws IOException {
        this(filename, ",");
    }

    void parseHeader() throws IOException {
        // read row
        String line = reader.readLine();
        if (line == null) {
            return;
        }
        String[] header = line.split(delimiter);
        // data processing in row
        for (int i = 0; i < header.length; i++) {
            // add column names to columnLabels and numbers to columnLabelsToInt
            columnLabels.add(header[i]);
            columnLabelsToInt.put(header[i],i);
        }
    }

    String[]current;
    public boolean next() throws IOException{
        // reads next row, splits into elements and assigns to current
        String line = null;
        try {
            line = reader.readLine();
        } catch (IOException e) { e.printStackTrace(); }
        if (line == null) {
            return false;
        }

        // start quote + group + comma + group + end quote
        line = line.replaceAll("\"([^\"]*),([^\"]*)\"", "$1#UNIQAL%%%SIGN#$2");

        // split into fields
        this.current = line.split(delimiter);

        // Restore commas and remove quotes from the ends of each field
        for (int i = 0; i < this.current.length; i++) {
            this.current[i] = this.current[i].replaceAll("#UNIQAL%%%SIGN#", ",");
            this.current[i] = this.current[i].replaceAll("\"", "");
        }

        return true;
    }

    List<String> getColumnLabels(){
        return this.columnLabels;
    }

    int getRecordLength(){
        if(current != null) {
            return this.current.length;
        }else {return 0;}
    }

    boolean isMissing(int columnIndex){
        if(columnIndex < this.current.length ){
            return this.get(columnIndex).isEmpty();
        }else {return true;}
    }

    boolean isMissing(String columnLabel){
        if(this.columnLabelsToInt.containsKey(columnLabel)){
            return this.get(columnLabel).isEmpty();
        }else {return true;}

    }


    public String get(int columnIndex){
        return this.current[columnIndex];
    }

    public String get(String columnLabel){
        return this.current[this.columnLabelsToInt.get(columnLabel)];
    }

    public int getInt(int columnIndex) throws Exception {
        if (this.get(columnIndex).isEmpty()) {
            throw new Exception("No value!");
        }
        return Integer.parseInt(this.current[columnIndex]);
    }

    public int getInt(String columnLabel) throws Exception {
        if (this.get(columnLabel).isEmpty()) {
            throw new Exception("No value!");
        }
        return Integer.parseInt(this.get(columnLabel));
    }

    public long getLong(int columnIndex) throws Exception {
        if (this.get(columnIndex).isEmpty()){
            throw new Exception("No value!");
        }
        return Long.parseLong(this.get(columnIndex));
    }

    public long getLong(String columnLabel) throws Exception{
        if (this.get(columnLabel).isEmpty()){
            throw new Exception("No value!");
        }
        return Long.parseLong(this.get(columnLabel));
    }

    public double getDouble(int columnIndex) throws Exception {
        if (this.get(columnIndex).isEmpty()) {
            throw new Exception("No value!");
        }
        return Double.parseDouble(this.current[columnIndex]);
    }

    public double getDouble(String columnName) throws Exception {
        if (this.get(columnName).isEmpty()) {
            throw new Exception("No value!");
        }
        return Double.parseDouble(this.current[this.columnLabelsToInt.get(columnName)]);
    }

    public LocalTime getTime(int columnIndex, String format) throws Exception {
        String timeString = this.get(columnIndex);
        if (timeString.isEmpty()) {
            throw new Exception("No value!");
        }
        return LocalTime.parse(timeString, DateTimeFormatter.ofPattern(format));
    }


    public LocalDate getDate(String columnLabel, String format) throws Exception {
        String dateString = this.get(columnLabel);
        if (dateString.isEmpty()) {
            throw new Exception("No value!");
        }
        return LocalDate.parse(dateString, DateTimeFormatter.ofPattern(format));
    }


}