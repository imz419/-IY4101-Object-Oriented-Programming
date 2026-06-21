import java.util.Scanner;
public class ShapeManagement {
    public static void main(String[] args) {
        ShapeList shapes = new ShapeList();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== SHAPE MANAGEMENT MENU =====");
            System.out.println("1: Add a shape");
            System.out.println("2: Remove a shape by position");
            System.out.println("3: Get information about a shape by position");
            System.out.println("4: Area and perimeter of a shape by position");
            System.out.println("5: Display information of all shapes");
            System.out.println("6: Translate all shapes");
            System.out.println("7: Scale all shapes");
            System.out.println("0: Quit program");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    //Add shape submenu
                    System.out.println("1: Rectangle, 2: Square, 3: Circle, 4: Triangle");
                    int shapeType = scanner.nextInt();

                    if (shapeType == 1) {
                        System.out.print("Enter x, y, width, length: ");
                        shapes.addShape(new Rectangle(
                                new Coordinates(scanner.nextInt(), scanner.nextInt()),
                                scanner.nextDouble(), scanner.nextDouble()));
                    } else if (shapeType == 2) {
                        System.out.print("Enter x, y, side: ");
                        shapes.addShape(new Square(
                                new Coordinates(scanner.nextInt(), scanner.nextInt()),
                                scanner.nextDouble()));
                    } else if (shapeType == 3) {
                        System.out.print("Enter x, y, radius: ");
                        shapes.addShape(new Circle(
                                new Coordinates(scanner.nextInt(), scanner.nextInt()),
                                scanner.nextDouble()));
                    } else if (shapeType == 4) {
                        System.out.print("Enter 6 coordinates (x1 y1 x2 y2 x3 y3): ");
                        shapes.addShape(new Triangle(
                                new Coordinates(scanner.nextInt(), scanner.nextInt()),
                                new Coordinates(scanner.nextInt(), scanner.nextInt()),
                                new Coordinates(scanner.nextInt(), scanner.nextInt())));
                    }
                    System.out.println("Shape added!");
                    break;

                case 2:
                    System.out.print("Enter position to remove: ");
                    shapes.removeShape(scanner.nextInt());
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    Shape s = shapes.getShape(scanner.nextInt());
                    if (s != null) System.out.println(s.display());
                    break;

                case 4:
                    System.out.print("Enter position: ");
                    Shape sh = shapes.getShape(scanner.nextInt());
                    if (sh != null) {
                        System.out.println("Area: " + sh.getArea());
                        System.out.println("Perimeter: " + sh.getPerimeter());
                    }
                    break;

                case 5:
                    System.out.println(shapes.display());
                    break;

                case 6:
                    System.out.print("Enter dx and dy: ");
                    shapes.translateShapes(scanner.nextInt(), scanner.nextInt());
                    System.out.println("All shapes translated!");
                    break;

                case 7:
                    System.out.print("Enter factor and sign (true=multiply, false=divide): ");
                    shapes.scale(scanner.nextInt(), scanner.nextBoolean());
                    System.out.println("All shapes scaled!");
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        } while (choice != 0);

        scanner.close();
    }
}
