package model;

public class BoundingBox {
    public double xmin = Double.NaN;
    public double ymin = Double.NaN;
    public double xmax = Double.NaN;
    public double ymax = Double.NaN;


    /**
     * Expands the bounding box to include the point (x,y)
     * If it was previously empty, it should only contain this point
     * @param x - x coordinate
     * @param y - y coordinate
     */
    void addPoint(double x, double y) {
        if (Double.isNaN(this.xmin) || x < this.xmin) {
            this.xmin = x;
        }

        if (Double.isNaN(this.xmax) || x > this.xmax) {
            this.xmax = x;
        }

        if (Double.isNaN(this.ymin) || y < this.ymin) {
            this.ymin = y;
        }

        if (Double.isNaN(this.ymax) || y > this.ymax) {
            this.ymax = y;
        }
    }

    /**
     * Checks if bounding box contains point (x,y)
     * @param x
     * @param y
     * @return
     */
    boolean contains(double x, double y){
        if(this.xmin<=x && x<=this.xmax && this.ymin<=y && y<=this.ymax){return true;}
        else {return false;}
    }

    /**
     * Checks if this bounding box contains another bounding box
     * @param bb
     * @return
     */
    public boolean contains(BoundingBox bb){
        if(this.xmin<=bb.xmin && bb.xmax<=this.xmax && this.ymin<=bb.ymin && bb.ymax<=this.ymax){return true;}
        else {return false;}
    }

    /**
     * Checks if this bounding box intersects with another bounding box
     * @param bb
     * @return
     */
    boolean intersects(BoundingBox bb){
        if (bb.xmin > this.xmax || bb.ymin > this.ymax || this.xmin > bb.xmax || this.ymin > bb.ymax) {return false; }
        else {return true;}
    }

    /**
     * Expands the bounding box to include another bounding box
     * If it was previously empty, it should be equal to the other bounding box
     * @param bb
     * @return
     */
    BoundingBox add(BoundingBox bb){
        if (Double.isNaN(this.xmin)) {
            this.xmin = bb.xmin;
        }else{
            this.xmin = Math.min(this.xmin, bb.xmin);
        }

        if (Double.isNaN(this.xmax)) {
            this.xmax = bb.xmax;
        }else{
            this.xmax = Math.max(this.xmax, bb.xmax);
        }

        if (Double.isNaN(this.ymin)) {
            this.ymin = bb.ymin;
        }else{
            this.ymin = Math.min(this.ymin, bb.ymin);
        }

        if (Double.isNaN(this.ymax)) {
            this.ymax = bb.ymax;
        }else{
            this.ymax = Math.max(this.ymax, bb.ymax);
        }

        return this;
    }

    /**
     * Checks if bounding box is empty
     * @return
     */
    boolean isEmpty(){
        if(Double.isNaN(this.xmin) || Double.isNaN(this.ymin) || Double.isNaN(this.xmax) || Double.isNaN(this.ymax)){return true;}
        else {return false;}
    }

    /**
     * Expands the bounding box to include another bounding box
     * If it was previously empty, it should be equal to the other bounding box
     * @param bb
     * @return
     */
    public boolean equals(Object obj){
        if (obj instanceof BoundingBox) {
            BoundingBox other = (BoundingBox) obj;

            // Check equality for each field
            return Double.compare(other.xmin, xmin) == 0 &&
                    Double.compare(other.ymin, ymin) == 0 &&
                    Double.compare(other.xmax, xmax) == 0 &&
                    Double.compare(other.ymax, ymax) == 0;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(xmin, ymin, xmax, ymax);
    }

    /**
     * Calculates and returns x coordinate of center
     * @return if !isEmpty() x coordinate of center else throws exception
     * (you choose the type)
     */
    double getCenterX(){
        if (!this.isEmpty()) {
            return (this.xmin + this.xmax) / 2;
        } else {
            throw new RuntimeException("Wrong BoundingBox!");
        }
    }
    /**
     * Calculates and returns y coordinate of center
     * @return if !isEmpty() współrzędna y środka else wyrzuca wyjątek
     * (sam dobierz typ)
     */
    double getCenterY(){
        if (!this.isEmpty()) {
            return (this.ymin + this.ymax) / 2;
        } else {
            throw new RuntimeException("Wrong BoundingBox!");
        }
    }

    /**
     * Calculates distance between centers of this bounding box and bbx
     * @param bbx rectangle to which the distance is calculated
     * @return if !isEmpty distance, else throws exception or returns maximum possible double value
     * Due to the fact that these are geographic coordinates, use the haversine formula instead of distance
     */
    double distanceTo(BoundingBox bbx){

        double R = 6371;
        if (!this.isEmpty() && !bbx.isEmpty()) {
            double center1_x = this.getCenterX();
            double center1_y = this.getCenterY();
            double center2_x = bbx.getCenterX();
            double center2_y = bbx.getCenterY();

            double dLat = Math.toRadians(center2_x - center1_x);
            double dLon = Math.toRadians(center2_y - center1_y);

            center1_x = Math.toRadians(center1_x);
            center2_x = Math.toRadians(center2_x);

            double a = Math.pow(Math.sin(dLat / 2), 2) +
                    Math.pow(Math.sin(dLon / 2), 2) *
                            Math.cos(center1_x) *
                            Math.cos(center2_x);


            double c = 2 * Math.asin(Math.sqrt(a));
            return R * c;

        } else {
            throw new RuntimeException("empty box");
        }
    }

    @Override
    public String toString() {
        return String.format("(xmin=%.5s, ymin=%.5s, xmax=%.5s, ymax=%.5s)",
                xmin, ymin, xmax, ymax);
    }







}
