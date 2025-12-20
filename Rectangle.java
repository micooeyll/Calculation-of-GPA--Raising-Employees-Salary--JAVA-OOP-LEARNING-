package src;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("White"); 
        this.width = width;
        this.height = height;
    }

    public Point getCornerLeftLow() {
        return location;
    }

    public Point getCornerLeftUpp() {
        return new Point(location.getX(),
                location.getY() + height);
    }

    public Point getCornerRightLow() {
        return new Point(location.getX() + width,
                location.getY());
    }

    public Point getCornerRightUpp() {
        return new Point(location.getX() + width,
                location.getY() + height);
    }

    public double getArea() {
        return width * height;
    }

    public void Print() {
        System.out.println("Rectangle");
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Area: " + getArea());
        super.Print();
    }
}

