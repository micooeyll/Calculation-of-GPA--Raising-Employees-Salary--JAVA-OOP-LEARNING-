package src;

public class Test {
	    public static void main(String[] args) {

	        Rectangle r = new Rectangle(4, 6);
	        r.setLocation(1, 2);
	        r.setColor("Blue");

	        System.out.println("---- RECTANGLE ----");
	        r.Print();
	        System.out.print("Left Low: "); r.getCornerLeftLow().Print();
	        System.out.print("Left Up: "); r.getCornerLeftUpp().Print();
	        System.out.print("Right Low: "); r.getCornerRightLow().Print();
	        System.out.print("Right Up: "); r.getCornerRightUpp().Print();

	        System.out.println();

	        Circle c = new Circle(5);
	        c.setCenter(3, 4);
	        c.setColor("Red");

	        System.out.println("---- CIRCLE ----");
	        c.Print();
	        System.out.print("Center: ");
	        c.getCenter().Print();
	    }
	}

