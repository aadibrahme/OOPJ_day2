import java.util.Scanner;

class Box1 {
    double length, width, height;

    double volume() {
        return length * width * height;
    }
}

public class Box {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Box1 b = new Box1();

        System.out.print("Enter length: ");
        b.length = sc.nextDouble();

        System.out.print("Enter width: ");
        b.width = sc.nextDouble();

        System.out.print("Enter height: ");
        b.height = sc.nextDouble();

        System.out.println("Volume = " + b.volume());

        sc.close();
    }
}

