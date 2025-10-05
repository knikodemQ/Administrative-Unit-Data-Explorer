package model;

import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.function.Predicate;
import data.CSVReader;
public class AdminUnitList {
    public List<AdminUnit> units = new ArrayList<>();
    public Map<Long, AdminUnit> idToAdminUnit = new HashMap<>();
    public Map<AdminUnit, Long> adminUnitToParentId = new HashMap<>();
    public Map<Long, List<AdminUnit>> parentIdToChildren = new HashMap<>();


    /**
     * Reads records from file and adds to list
     * @param filename file name
     */

    public void read(String filename) throws IOException {

        CSVReader reader1 = null;

        try {
            reader1 = new CSVReader(filename, ",", true);
        } catch (IOException e) {e.printStackTrace();}

        //int i = 0;

        while (reader1 != null && reader1.next() ) {
            AdminUnit adminUnit = new AdminUnit();
            adminUnit.name = reader1.get("name");
            //i++;


            try {
                adminUnit.adminLevel = reader1.getInt("admin_level");
            } catch (Exception e) {
                adminUnit.adminLevel = -1;
            }

            try {
                adminUnit.population = reader1.getDouble("population");
            } catch (Exception e) {
                adminUnit.population = -1.0;
            }

            try {
                adminUnit.area = reader1.getDouble("area");
            } catch (Exception e) {
                adminUnit.area = -1.0;
            }

            try {
                adminUnit.bbox.addPoint(reader1.getDouble("x1"), reader1.getDouble("y1"));
                adminUnit.bbox.addPoint(reader1.getDouble("x2"), reader1.getDouble("y2"));
                adminUnit.bbox.addPoint(reader1.getDouble("x3"), reader1.getDouble("y3"));
                adminUnit.bbox.addPoint(reader1.getDouble("x4"), reader1.getDouble("y4"));
            } catch (Exception e) {
                adminUnit.bbox = new BoundingBox();
            }

            try {
                adminUnit.density = reader1.getDouble("density");
            } catch (Exception e) {
                adminUnit.density = -1.0;
            }
            long parentId = -1;
            try {
                parentId = reader1.getLong("parent");
            } catch (Exception e) {}

            try {
                this.idToAdminUnit.put(reader1.getLong("id"), adminUnit);
            } catch (Exception e) {}

            this.adminUnitToParentId.put(adminUnit, parentId);

            if (!this.parentIdToChildren.containsKey(parentId)) {
                this.parentIdToChildren.put(parentId, new ArrayList<>());
            }

            this.parentIdToChildren.get(parentId).add(adminUnit);

            this.units.add(adminUnit);
        }

    }


    /**
     * Prints content using AdminUnit.toString()
     * @param out output stream
     */
    void list(PrintStream out){
        for (AdminUnit unit : units) {
            out.println(unit.toString());
            out.println(unit.bbox.toString());
            //out.println(unit);
        }
    }
    /**
     * Prints at most 'limit' elements starting from element at 'offset' index
     * @param out - output stream
     * @param offset - starting element index
     * @param limit - maximum number of elements to print
     */
    void list(PrintStream out,int offset, int limit ){
        int end = Math.min(offset+limit, this.units.size());
        for(int i= offset ; i<end; i++){
            out.println(units.get(i));

        }
    }

    /**
     * Returns a new list containing AdminUnit objects whose name matches the pattern
     * @param pattern - name pattern
     * @param regex - if true, use String matches(); if false use contains()
     * @return subset of elements whose names meet selection criteria
     */
    public AdminUnitList selectByName(String pattern, boolean regex){
        AdminUnitList ret = new AdminUnitList();
        for(AdminUnit unit :this.units){
            if(regex == false) {
                if (unit.name.toLowerCase().contains(pattern.toLowerCase())) {
                    ret.units.add(unit);
                }
            } else {
                if (unit.name.matches(pattern)) {
                    ret.units.add(unit);
                }
            }
        }
        return ret;
    }
    
    public AdminUnitList selectByName(String pattern, boolean regex, int offset, int limit){
        AdminUnitList ret = new AdminUnitList();
        int count = 0;
        int added = 0;
        
        for(AdminUnit unit : this.units){
            boolean matches = false;
            
            if(regex == false) {
                if (unit.name.contains(pattern)) {
                    matches = true;
                }
            } else {
                if (unit.name.matches(pattern)) {
                    matches = true;
                }
            }
            
            if (matches) {
                if (count >= offset && added < limit) {
                    ret.units.add(unit);
                    added++;
                }
                count++;
                
                if (added >= limit) {
                    break;
                }
            }
        }
        
        return ret;
    }

    /**
     * Returns list of units neighboring the given unit at the same admin_level hierarchy.
     * So neighbors of voivodeships are voivodeships, counties - counties, communes - communes, localities - other localities
     * @param unit - unit whose neighbors should be determined
     * @param maxdistance - parameter used only for localities, maximum radius distance from unit center
     * @return list filled with neighbors
     */


    public AdminUnitList getNeighbors(AdminUnit unit, double maxdistance){
        AdminUnitList neighbors = new AdminUnitList();
        for (AdminUnit full_Unit : this.units) {
            if(full_Unit.adminLevel == unit.adminLevel && !Objects.equals(full_Unit.name, unit.name)){
                try {
                    double distance = unit.bbox.distanceTo(full_Unit.bbox);
                    
                    // For localities (level 8), check distance
                    if (unit.adminLevel == 8 && distance <= maxdistance) {
                        neighbors.units.add(full_Unit);
                    }
                    // For other levels, check intersects or close distance
                    else if (unit.adminLevel != 8 && (unit.bbox.intersects(full_Unit.bbox) || distance <= maxdistance)) {
                        neighbors.units.add(full_Unit);
                    }
                } catch (RuntimeException e) {
                    // If distance calculation fails, fall back to intersects for non-localities
                    if (unit.adminLevel != 8 && unit.bbox.intersects(full_Unit.bbox)) {
                        neighbors.units.add(full_Unit);
                    }
                }

            }

        }
        return neighbors;
    }
    /**
     * Sorts the given list of units (in place)
     * @return this
     */

    public AdminUnitList sortInplaceByName() {
        class NameComparator implements Comparator<AdminUnit> {
            @Override
            public int compare(AdminUnit t, AdminUnit t1) {
                return t.name.compareToIgnoreCase(t1.name);
            }
        }

        this.units.sort(new NameComparator());
        return this;
    }

    /**
     * Sorts the given list of units (in place)
     * @return this
     */

    public AdminUnitList sortInplaceByArea() {
        this.units.sort(new Comparator<AdminUnit>() {
            @Override
            public int compare(AdminUnit t, AdminUnit t1) {
                return Double.compare(t.area, t1.area);
            }
        });
        return this;
    }

    /**
     * Sorts the given list of units (in place)
     * @return this
     */

    public AdminUnitList sortInplaceByPopulation() {
        this.units.sort((AdminUnit t, AdminUnit t1) -> Double.compare(t.population, t1.population));
        return this;
    }

    public AdminUnitList sortInplace(Comparator<AdminUnit> cmp) {
        this.units.sort(cmp);
        return this;
    }

    public AdminUnitList sort(Comparator<AdminUnit> cmp) {
        AdminUnitList result = new AdminUnitList();
        result.units.addAll(this.units);
        result.sortInplace(cmp);
        return result;
    }

    /**
     *
     * @param pred reference to predicate object
     * @return new list containing only units
     * for which the test() method returns true
     */

    public AdminUnitList filter(Predicate<AdminUnit> pred) {
        AdminUnitList result = new AdminUnitList();
        for (AdminUnit unit : this.units) {
            if (pred.test(unit)) {
                result.units.add(unit);
            }
        }
        return result;
    }

    /**
     * Returns at most limit elements satisfying predicate
     * @param pred - predicate
     * @param limit - maximum number of elements
     * @return new list
     */
    public AdminUnitList filter(Predicate<AdminUnit> pred, int limit){
        AdminUnitList result = new AdminUnitList();
        for (AdminUnit unit : this.units) {
            if (pred.test(unit)) {
                if (result.units.size() <= limit)
                    result.units.add(unit);
            }
        }

        return result;
    }

    /**
     * Returns at most limit elements satisfying predicate starting from offset
     * Offset is calculated after filtering
     * @param pred - predicate
     * @param offset - starting element index
     * @param limit - maximum number of elements
     * @return new list
     */
    public AdminUnitList filter(Predicate<AdminUnit> pred, int offset, int limit){
        AdminUnitList result = new AdminUnitList();
        int count = 0;

        for (AdminUnit unit : this.units) {
            if (pred.test(unit)) {
                if (result.units.size() <= limit) {
                    result.units.add(unit);
                    count++;
                    if(count+offset>=limit){break;}
                }

            }
        }

        return result;

    }
}


