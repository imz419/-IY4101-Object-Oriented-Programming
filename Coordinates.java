public class Coordinates {
    private int x;
    private int y;

    // Constructor
    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getters
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    // Calculate distance to another point
    public double distance(Coordinates p) {
        return Math.sqrt(Math.pow(p.getX() - this.x,2) + Math.pow(p.getY() - this.y, 2));


    }
    // Move the point
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
    // Scale the point (multiply or divide)
    public void scale(int factor, boolean sign) {
        if (sign) {
            this.x *= factor;
            this.y *= factor;
        } else {
            this.x /= factor;
            this.y /= factor;
        }
    }
    // Display as string
    public String display() {
        return "x=" + x + ", Y=" + y;

    }
}
