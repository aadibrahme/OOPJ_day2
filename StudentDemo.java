import java.util.Scanner;

class Student {
    int roll;
    String name;
    double cgpa;
}

public class StudentDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] s = new Student[n];

        for(int i = 0; i < n; i++) {
            s[i] = new Student();

            System.out.print("Enter Roll No: ");
            s[i].roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            s[i].name = sc.nextLine();

            System.out.print("Enter CGPA: ");
            s[i].cgpa = sc.nextDouble();
            sc.nextLine();
        }

        double min = s[0].cgpa;
        String minName = s[0].name;

        for(int i = 0; i < n; i++) {
            if(s[i].cgpa < min) {
                min = s[i].cgpa;
                minName = s[i].name;
            }
        }

        System.out.println("\nStudent Details:");
        for(int i = 0; i < n; i++) {
            System.out.println(s[i].roll + " " + s[i].name + " " + s[i].cgpa);
        }

        System.out.println("Student with lowest CGPA: " + minName);

        sc.close();
    }
}

