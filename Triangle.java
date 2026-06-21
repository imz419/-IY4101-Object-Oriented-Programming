public class Triangle extends Shape {
    private Coordinates vertexA;
    private Coordinates vertexB;
    private Coordinates vertexC;

    //Constructor
    public Triangle(Coordinates a, Coordinates b, Coordinates c) {
        super(3, new Coordinates(0, 0));  //3 sides dummy position
        this.vertexA = a;
        this.vertexB = b;
        this.vertexC = c;
    }
    //Calculate distance between two vertices
    private double sideLength(Coordinates p1, Coordinates p2) {
        return p1.distance(p2);
    }
    @Override
    public double getArea() {
        double a = sideLength(vertexA, vertexB);
        double b = sideLength(vertexB, vertexC);
        double c = sideLength(vertexC, vertexA);
        double s = (a + b + c) / 2;   // semi perimeter
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));   //Heron's formula
    }
    @Override
    public double getPerimeter() {
        return sideLength(vertexA, vertexB) +
                sideLength(vertexB, vertexC) +
                sideLength(vertexC, vertexA);

    }
    @Override
    public void translate(int dx, int dy) {
        vertexA.translate(dx, dy);
        vertexB.translate(dx, dy);
        vertexC.translate(dx, dy);
    }
    @Override
    public void scale(int factor, boolean sign) {
        vertexA.scale(factor, sign);
        vertexB.scale(factor, sign);
        vertexC.scale(factor, sign);
    }
    @Override
    public String display() {
        return "Triangle with vertices: A(" + vertexA.display() +
                "), B(" + vertexB.display() + "),C(" + vertexC.display() +
                "), Area=" + getArea() + ", Perimeter=" + getPerimeter();
    }
}
