package src;

public class Shape {
    protected String color;
    protected Point location;

    public Shape(String color) {
        this.color = color;
        this.location = new Point(0, 0);
    }

    public double getX() {
        return location.getX();
    }

    public double getY() {
        return location.getY();
    }

    public void setLocation(double x, double y) {
        location.setX(x);
        location.setY(y);
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void Print() {
        System.out.println("Color: " + color);
        System.out.print("Location: ");
        location.Print();
    }
}

