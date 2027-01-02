class Shape {
    double radius, length, breadth;

    // Default constructor
    public Shape() {
        System.out.println("Implicit or default constructor called");
    }

    // Parameterized constructor for Circle
    public Shape(double radius) {
        this.radius = radius;
    }

    // Parameterized constructor for Triangle, Square, or Rectangle
    public Shape(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void displayArea() {
        System.out.println("The area of the following:");
        System.out.println("Circle: " + (3.14 * radius * radius));
        System.out.println("Triangle: " + (0.5 * length * breadth));
        
        if (length == breadth) {
            System.out.println("Square: " + (length * breadth));
        } else {
            System.out.println("Rectangle: " + (length * breadth));
        }
    }
}

public class P2New {
    public static void main(String[] args) {
        System.out.println("Demo of constructor overloading");
        
        Shape s1 = new Shape();
        Shape s2 = new Shape(50f);
        Shape s3 = new Shape(25f, 35f);
        
        s1.displayArea();
        System.out.println("----------");
        s2.displayArea();
        System.out.println("----------");
        s3.displayArea();
    }
}