/*Name: YOKESHWARAN A; Reg.no: 2117250020528*/
package expt7;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main11 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			int A=sc.nextInt();
			int B=sc.nextInt();
			if(A==0 && B==0) {
				System.out.println("Error: Division by zero is not allowed.");
				return;
			}
			int result=A/B;
			if(A>0 && B>0) {
				System.out.println("Quotient = "+result);
			}else{
				System.out.println("Result= "+result);
			}
		}catch(ArithmeticException e) {
			System.out.println("Exception: /by zero");
		}catch(InputMismatchException e){
			System.out.println("Invalid Input");
		}finally {
			System.out.println("Program execuition completed");
			System.out.println("================");
			System.out.println("YOKESHWARAN A");
			System.out.println("2117250020528");
			System.out.println("================");
		}
		sc.close();
	}
}
