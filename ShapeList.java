import java.util.ArrayList;
public class ShapeList {
    private ArrayList<Shape> listOfShapes;

    //Constructor
    public ShapeList() {
        listOfShapes = new ArrayList<>();
    }
    //Add a shape to the list
    public void addShape(Shape s) {
        listOfShapes.add(s);
    }
    //Get shape at position (with error checking)
    public Shape getShape(int pos) {
        if (pos >= 0 && pos < listOfShapes.size()) {
            return listOfShapes.get(pos);
        }
        System.out.println("Error: No shape at position" + pos);
        return null;
    }
    //Remove shape at position (with error checking)
    public Shape removeShape(int pos) {
        if (pos >= 0 && pos < listOfShapes.size()) {
            return listOfShapes.remove(pos);
        }
        System.out.println("Error: No shape at position " + pos);
        return null;
    }
    //Translate all shapes
    public void translateShapes(int dx, int dy) {
        for (Shape s : listOfShapes) {
            s.translate(dx, dy);
        }
    }
    public void scale(int factor, boolean sign) {
        for (Shape s : listOfShapes) {
            s.scale(factor, sign);
        }
    }
    //Get number of shapes
    public int getNumberOfShapes() {
        return listOfShapes.size();

    }
    //Display all shapes
    public String display() {
        String result = "";
        for (int i = 0; i < listOfShapes.size(); i++) {
            result += "Shape" + i + ": " + listOfShapes.get(i).display()
                    + "\n";

        }
        return result;

    }
}
