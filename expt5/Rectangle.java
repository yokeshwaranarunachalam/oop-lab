package lab;
/*Name: YOKESHWARAN A, Reg.no: 2117250020528*/
import java.util.Scanner;

class Shape {
	static double x;
	static int l;
	static int w;
}

class Circle extends Shape {
    static void area(double r) {
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }
}

class Rectangle extends Shape {
    static void area(int l, int w) {
        System.out.println("Area of Rectangle = " + (l * w));
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Circle c = new Circle();
        Rectangle r = new Rectangle();


        System.out.print("Enter Radius: ");
        x = sc.nextDouble();

        System.out.print("Enter Length: ");
        l = sc.nextInt();

        System.out.print("Enter Width: ");
        w = sc.nextInt();

        c.area(x);
        r.area(l, w);
        sc.close();
        System.out.println("----------------------------");
    	System.out.println("Name: YOKESHWARAN A");
    	System.out.println("Reg. no: 2117250020528");
    	System.out.println("----------------------------");
    }
    
}

