package lab;
import java.util.Scanner;
public class sum {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int sum = 0;
		int n;
		System.out.println("Enter the limit:");
		n = sc.nextInt();
		if(n>=0) {
			for(int i=0; i<=n; i++) {
			sum += i;
			}
			System.out.println("Sum form 1 to "+n+" is:"+sum);
		}
		else {
			System.out.println("Invalid input:N cannot be negative");
		}
		
		System.out.println("----------------------------");
		System.out.println("Name: YOKESHWARAN A");
		System.out.println("Reg. no: 2117250020528");
		System.out.println("----------------------------");
	}

}
