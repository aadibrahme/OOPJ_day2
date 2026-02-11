class RectArea {

    double length, breadth;

    // Default Constructor
    RectArea() {
        length = 0;
        breadth = 0;
    }

    // Parameterized Constructor
    RectArea(double l, double b) {
        length = l;
        breadth = b;
    }

    double area() {
        return length * breadth;
    }

    public static void main(String[] args) {

        RectArea r1 = new RectArea();
        System.out.println("Area using default constructor = " + r1.area());

        RectArea r2 = new RectArea(10, 5);
        System.out.println("Area using parameterized constructor = " + r2.area());
    }
}

