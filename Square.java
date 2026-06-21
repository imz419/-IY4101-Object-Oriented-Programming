public class Square extends Shape {
    private double side;

    //Constructor
    public Square(Coordinates coord, double side) {
        super(4, coord);  //Square has 4 sides
        this.side = side;
    }
    @Override
    public double getArea() {
        return side * side;
    }
    @Override
    public double getPerimeter() {
        return 4 * side;
    }
    @Override
    public void scale(int factor, boolean sign) {
        if (sign) {
            side *= factor;
        } else {
            side /= factor;
        }
        position.scale(factor, sign);
    }
    @Override
    public String display() {
        return "Square at (" + position.display() +
                "), Side=" + side +
                ", Area=" + getArea() + ", Perimeter="
                + getPerimeter();
    }

}
