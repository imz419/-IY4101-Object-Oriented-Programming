public abstract class Shape {
    protected Coordinates position;
    protected int sides;

    //Constructor
    public Shape(int noOfSides, Coordinates coord) {
        this.sides = noOfSides;
        this.position = coord;
    }
    //Getters
    public Coordinates getCoordinates() {
        return position;
    }
    public int getSides() {
        return sides;
    }
    //Setter
    public void setCoordinates(Coordinates newCoord) {
        this.position = newCoord;
    }
    //Translate (move) the shape - inherited by subclasses
    public void translate(int dx, int dy) {
        position.translate(dx, dy);
    }

    //Abstract methods - subclasses must implement these
    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void scale(int factor,boolean sign);
    public abstract String display();

}
