public class Circle extends Shape {
    private double radius;

    //Constructor
    public Circle(Coordinates coord, double radius) {
        super(0, coord); //Circle has 0 sides
        this.radius = radius;
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    @Override
    public void scale(int factor, boolean sign) {
        if (sign) {
            radius *= factor;
        } else {
            radius /= factor;
        }
        position.scale(factor, sign);
    }
    @Override
    public String display() {
        return "Circle at (" + position.display() +
                "), Radius=" + radius + ", Area=" + getArea()
                + ", Perimeter" + getPerimeter();

    }
}
