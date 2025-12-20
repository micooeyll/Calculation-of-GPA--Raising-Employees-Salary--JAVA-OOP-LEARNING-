package src;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("White"); 
        this.radius = radius;
    }

    public void setCenter(double x, double y) {
        setLocation(x, y);
    }

    public Point getCenter() {
        return location;
    }

    public void Print() {
        System.out.println("Circle");
        System.out.println("Radius: " + radius);
        super.Print();
    }
}
