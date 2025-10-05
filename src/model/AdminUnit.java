package model;

import java.util.ArrayList;
import java.util.List;

public class AdminUnit {
    public String name;
    public int adminLevel;
    public double population;
    public double area;
    public double density;
    public AdminUnit parent;
    public BoundingBox bbox = new BoundingBox();
    public List<AdminUnit> children = new ArrayList<>();

    public String toString(){
        return String.format("[name]: %s [admin_level]: %d [population]: %.2f [area]: %.2f [bbox]: %s", this.name, this.adminLevel, this.population, this.area, this.bbox.toString());
    }

    void fixMissingValues() {
        if (this.density == -1.0) {
            this.density = this.parent.density;
        }
        if (this.parent.density == -1.0) {
            this.parent.fixMissingValues();
        }
        if (this.population == -1.0){
            this.population = this.area * this.density;
        }
        for (AdminUnit child : children) {
            child.fixMissingValues();
        }
    }

    /**
     * Calculate distance to another AdminUnit using bounding boxes
     */
    public double distanceTo(AdminUnit unit) {
        if (this.bbox == null || unit.bbox == null) {
            return Double.MAX_VALUE; 
        }
        return this.bbox.distanceTo(unit.bbox);
    }
}
