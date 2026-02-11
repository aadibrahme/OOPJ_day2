class Subtract {

    int subtract(int a, int b) {
        return a - b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    int subtract(int a, int b, int c) {
        return a - b - c;
    }

    public static void main(String[] args) {

        Subtract s = new Subtract();

        System.out.println("Subtract int: " + s.subtract(10, 5));
        System.out.println("Subtract double: " + s.subtract(10.5, 5.2));
        System.out.println("Subtract three numbers: " + s.subtract(20, 5, 3));
    }
}
