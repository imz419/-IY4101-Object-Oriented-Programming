public class Rectangle extends Shape{
    private double width;
    private double length;

    //Constructor
    public Rectangle(Coordinates coord, double width, double length){
        super(4, coord);  //Rectangle has 4 sides
        this.width = width;
        this.length = length;
    }

    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return 2 * width + 2 * length;
    }
    @Override
    public void scale(int factor, boolean sign) {
        if (sign) {
            width *= factor;
            length *= factor;
        } else {
            width /= factor;
            length /= factor;
        }
        position.scale(factor, sign);
        }

    @Override
    public String display() {
        return "Rectangle at (" + position.display() + "), Width=" + width + ", Length=" + length + ", Area=" + getArea() + ", Perimeter=" + getPerimeter();
    }
}

