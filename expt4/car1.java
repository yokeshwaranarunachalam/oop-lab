package lab;
/* Name: YOKESHWARAN A, Reg.no: 2117250020528 */
import java.util.Scanner;
public class car1 {

String Model;
String Colour;

public void start() {
    System.out.println(Model + " (" + Colour + ") has started.");
}

public void stop() {
    System.out.println(Model + " (" + Colour + ") has stopped.");
}

public static void main(String[] args) {
	
      Scanner sc = new Scanner(System.in);
      car1 o =new car1();
      System.out.print("Model=");
    
       o.Model = sc.nextLine();

       System.out.print("Colour=");
    o.Colour = sc.nextLine();

    o.start();
    o.stop();
    //o.start();
    
    System.out.print("Colour=");
    o.Colour = sc.nextLine();

    o.start();

    car1 a1 = new car1();
    car1 a2 = new car1();

    System.out.print("Model=");
    a1.Model = sc.nextLine();

    System.out.print("Colour=");
    a1.Colour = sc.nextLine();
    System.out.print("Model=");
    a2.Model = sc.nextLine();

    System.out.print("Colour=");
    a2.Colour = sc.nextLine();
    a1.start();
    a1.stop();
    a2.start();
    a2.stop();
    System.out.println("----------------------------");
    System.out.println("Name: YOKESHWARAN A");
    System.out.println("Reg. no: 2117250020528");
    System.out.println("----------------------------");
    sc.close();
}
}
